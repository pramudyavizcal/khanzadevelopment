import bridging.BayiIhsService;
import bridging.RegistrasiIhsService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.sun.net.httpserver.HttpServer;
import java.lang.reflect.*;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicInteger;

/** Dummy fixtures and loopback HTTP only. Never contacts SATUSEHAT or writes patient records. */
public class BayiIhsTest {
    private static final ObjectMapper JSON=new ObjectMapper();
    interface Checked { void run() throws Exception; }
    private static void check(boolean ok,String message) { if(!ok) throw new AssertionError(message); }
    private static void reject(Checked test) throws Exception {
        try { test.run(); } catch(BayiIhsService.Problem expected) { return; }
        throw new AssertionError("Invalid or ambiguous result accepted");
    }
    private static BayiIhsService.Form form(int order) {
        BayiIhsService.Form f=new BayiIhsService.Form(new BayiIhsService.Bayi("TEST-BABY","-","BAYI UJI "+order,"2026-01-01","L","","",""));
        f.nikIbu="1234567890123456"; f.alamat="ALAMAT UJI"; f.kota="KOTA UJI"; f.pos="12345";
        f.provinsi="32"; f.kabupaten="3212"; f.kecamatan="321212"; f.kelurahan="3212122013";
        f.rt="001"; f.rw="002"; f.urutan=order; return f;
    }
    private static ObjectNode patient(BayiIhsService.Form f,String id) throws Exception {
        ObjectNode p=BayiIhsService.payload(f); p.put("id",id); return p;
    }
    private static ObjectNode bundle(JsonNode... patients) {
        ObjectNode b=JSON.createObjectNode(); b.put("resourceType","Bundle"); b.put("type","searchset"); b.put("total",patients.length);
        for(JsonNode p:patients) b.withArray("entry").addObject().set("resource",p);
        return b;
    }
    public static void main(String[] args) throws Exception {
        BayiIhsService.Form first=form(1),second=form(2);
        ObjectNode p1=patient(first,"IHS-ONE"),p2=patient(second,"IHS-TWO");
        check("IHS-TWO".equals(BayiIhsService.parseSearch(bundle(p1,p2),second).id),"Must select correct twin, not first entry");
        check("IHS-ONE".equals(BayiIhsService.parseSearch(bundle(p2,p1),first).id),"Order independent matching");
        check(BayiIhsService.parseSearch(bundle(p1),second).id.isEmpty(),"A sibling is not the selected baby");
        check(BayiIhsService.parseSearch(bundle(),first).id.isEmpty(),"Valid empty response");
        ObjectNode masked=patient(second,"IHS-TWO");
        ((ObjectNode)masked.path("identifier").get(0)).put("value","################");
        check("IHS-TWO".equals(BayiIhsService.parseCreated(masked,second)),"Masked maternal NIK accepted with exact demographics");
        ObjectNode wrongMother=patient(second,"IHS-TWO");
        ((ObjectNode)wrongMother.path("identifier").get(0)).put("value","9999999999999999");
        reject(()->BayiIhsService.parseCreated(wrongMother,second));
        reject(()->BayiIhsService.parseCreated(p1,second));
        reject(()->BayiIhsService.parseSearch(bundle(p2,patient(second,"DIFFERENT")),second));
        ObjectNode conflict=patient(second,"IHS-TWO"); ((ObjectNode)conflict.path("name").get(0)).put("text","**masked**");
        reject(()->BayiIhsService.parseSearch(bundle(conflict),second));
        ObjectNode missing=patient(second,"IHS-TWO"); missing.remove("multipleBirthInteger");
        reject(()->BayiIhsService.parseSearch(bundle(missing),second));
        reject(()->BayiIhsService.parseSearch(JSON.createObjectNode(),second));
        ObjectNode paged=bundle(p1); paged.withArray("link").addObject().put("relation","next");
        reject(()->BayiIhsService.parseSearch(paged,first));
        ObjectNode truncated=bundle(p1); truncated.put("total",2);
        reject(()->BayiIhsService.parseSearch(truncated,first));
        ObjectNode single=BayiIhsService.payload(form(0));
        check(single.path("multipleBirthInteger").asInt(-1)==0,"Singleton order zero");
        check("S".equals(single.path("maritalStatus").path("coding").path(0).path("code").asText()),"Newborn never married");
        check(!single.has("telecom") && !single.has("contact"),"Do not invent optional contact data");
        BayiIhsService.Form invalid=form(1); invalid.kelurahan="9999999999";
        reject(()->BayiIhsService.payload(invalid));
        final BayiIhsService.Form invalidNik=form(1); invalidNik.nikIbu="";
        reject(()->BayiIhsService.payload(invalidNik));
        httpTests();
        System.out.println("PASS: newborn payload, twins, maternal identity, ambiguous/incomplete results, HTTP 200/201/error; no real API calls.");
    }
    private static void httpTests() throws Exception {
        AtomicInteger calls=new AtomicInteger();
        HttpServer server=HttpServer.create(new InetSocketAddress("127.0.0.1",0),0);
        server.createContext("/Patient",exchange->{
            calls.incrementAndGet();
            int code=exchange.getRequestURI().getQuery().equals("created")?201:exchange.getRequestURI().getQuery().equals("error")?422:200;
            boolean valid="POST".equals(exchange.getRequestMethod()) && "application/fhir+json".equals(exchange.getRequestHeaders().getFirst("Content-Type"))
                    && "Bearer TEST-ONLY".equals(exchange.getRequestHeaders().getFirst("Authorization"));
            JsonNode body=JSON.readTree(exchange.getRequestBody()); valid &= "Patient".equals(body.path("resourceType").asText());
            byte[] response=(code==422?"{\"resourceType\":\"OperationOutcome\"}":"{\"resourceType\":\"Patient\",\"id\":\"TEST\"}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(valid?code:400,response.length);
            try(java.io.OutputStream out=exchange.getResponseBody()) { out.write(response); }
        });
        server.start();
        try {
            RegistrasiIhsService api=new RegistrasiIhsService(); // Reads configuration, does not decrypt/request credentials.
            Method request=RegistrasiIhsService.class.getDeclaredMethod("request",String.class,String.class,String.class,boolean.class);
            request.setAccessible(true);
            String url="http://127.0.0.1:"+server.getAddress().getPort()+"/Patient?";
            for(String status:new String[]{"created","existing"}) {
                JsonNode result=(JsonNode)request.invoke(api,url+status,"{\"resourceType\":\"Patient\"}","TEST-ONLY",true);
                check("TEST".equals(result.path("id").asText()),"Accept POST 200 and 201");
            }
            try { request.invoke(api,url+"error","{\"resourceType\":\"Patient\"}","TEST-ONLY",true); throw new AssertionError("422 accepted"); }
            catch(InvocationTargetException e) {
                check(e.getCause() instanceof RegistrasiIhsService.ApiFailure,"Typed API failure");
                RegistrasiIhsService.ApiFailure failure=(RegistrasiIhsService.ApiFailure)e.getCause();
                check(failure.status==422 && !failure.tokenRequest,"Correct POST failure stage");
            }
            check(calls.get()==3,"Never retry POST automatically");
        } finally { server.stop(0); }
    }
}
