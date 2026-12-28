import bridging.NikIhsService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

/** Offline dummy fixtures. Never sends the user's examples to SATUSEHAT. */
public class NikIhsTest {
    private static final ObjectMapper JSON=new ObjectMapper();
    interface Checked { void run() throws Exception; }
    private static void check(boolean b,String message) { if(!b) throw new AssertionError(message); }
    private static void rejected(Checked task) throws Exception {
        try { task.run(); } catch(NikIhsService.Problem expected) { return; }
        throw new AssertionError("Invalid input/result accepted");
    }
    private static NikIhsService.Form form() {
        NikIhsService.Form f=new NikIhsService.Form(new NikIhsService.Pasien("TEST-RM","1234567890123456","PASIEN UJI","2000-01-02","P","ALAMAT UJI","KONTAK UJI","MENIKAH"));
        f.alamat="ALAMAT UJI"; f.kota="KOTA UJI"; f.pos="12345"; f.provinsi="35"; f.kabupaten="3523";
        f.kecamatan="352308"; f.desa="3523082004"; f.rt="009"; f.rw="004"; f.nikah=NikIhsService.Nikah.M;
        return f;
    }
    private static ObjectNode bundle(int total,JsonNode... patients) {
        ObjectNode b=JSON.createObjectNode(); b.put("resourceType","Bundle"); b.put("type","searchset"); b.put("total",total);
        for(JsonNode p:patients) b.withArray("entry").addObject().set("resource",p); return b;
    }
    public static void main(String[] args) throws Exception {
        NikIhsService.Form f=form(); ObjectNode payload=NikIhsService.payload(f);
        check("https://fhir.kemkes.go.id/id/nik".equals(payload.path("identifier").path(0).path("system").asText()),"Use patient NIK, never maternal NIK");
        check(f.pasien.nik.equals(payload.path("identifier").path(0).path("value").asText()),"NIK from selected RM");
        check("female".equals(payload.path("gender").asText()),"Gender from master patient");
        check("M".equals(payload.path("maritalStatus").path("coding").path(0).path("code").asText()),"Selected marital status");
        check(!payload.has("contact") && !payload.has("telecom"),"Never invent contact data");
        ObjectNode response=payload.deepCopy(); response.put("id","P-TEST-ID");
        response.withArray("identifier").addObject().put("system","https://fhir.kemkes.go.id/id/ihs-number").put("value","OTHER-ID");
        NikIhsService.Hasil result=NikIhsService.parsePatient(response,f.pasien.nik);
        check("P-TEST-ID".equals(result.id),"Read root Patient.id, not identifier.value");
        check(!result.berbeda(f.pasien),"Same demographics match");
        ObjectNode different=response.deepCopy(); different.put("gender","male"); ((ObjectNode)different.path("name").get(0)).put("text","NAMA LAIN");
        NikIhsService.Hasil review=NikIhsService.parsePatient(different,f.pasien.nik);
        check(review.berbeda(f.pasien) && "NAMA LAIN".equals(review.nama) && "male".equals(review.gender),"Expose mismatch for explicit review, not automatic storage");
        ObjectNode masked=response.deepCopy(); ((ObjectNode)masked.path("identifier").get(0)).put("value","################");
        check("P-TEST-ID".equals(NikIhsService.parsePatient(masked,f.pasien.nik).id),"Handle masked NIK from exact NIK query");
        ObjectNode wrong=response.deepCopy(); ((ObjectNode)wrong.path("identifier").get(0)).put("value","9999999999999999");
        rejected(()->NikIhsService.parsePatient(wrong,f.pasien.nik));
        ObjectNode noId=response.deepCopy(); noId.remove("id"); rejected(()->NikIhsService.parsePatient(noId,f.pasien.nik));
        ObjectNode inactive=response.deepCopy(); inactive.put("active",false); rejected(()->NikIhsService.parsePatient(inactive,f.pasien.nik));
        ObjectNode missing=response.deepCopy(); missing.remove("birthDate");
        check(NikIhsService.parsePatient(missing,f.pasien.nik).berbeda(f.pasien),"Missing demographics require review");
        check(NikIhsService.parseSearch(bundle(0),f.pasien.nik)==null,"Only valid empty search permits create");
        rejected(()->NikIhsService.parseSearch(bundle(1),f.pasien.nik));
        rejected(()->NikIhsService.parseSearch(JSON.createObjectNode().put("resourceType","OperationOutcome"),f.pasien.nik));
        ObjectNode next=response.deepCopy(); next.put("id","SECOND");
        check("P-TEST-ID".equals(NikIhsService.parseSearch(bundle(2,response,next),f.pasien.nik).id),"Preserve first response entry");
        rejected(()->NikIhsService.parseSearch(bundle(2,wrong,next),f.pasien.nik));
        NikIhsService.Form bad=form(); bad.nikah=null; rejected(()->NikIhsService.payload(bad));
        NikIhsService.Form contact=form(); contact.kontak="KONTAK UJI"; contact.telepon="0800000000";
        check("0800000000".equals(NikIhsService.payload(contact).path("contact").path(0).path("telecom").path(0).path("value").asText()),"Phone belongs to contact");
        NikIhsService.Form orphanPhone=form(); orphanPhone.telepon="0800000000"; rejected(()->NikIhsService.payload(orphanPhone));
        check(!NikIhsService.error(new Exception("SECRET_SENTINEL")).contains("SECRET_SENTINEL"),"Do not expose arbitrary exception data");
        bridging.RegistrasiIhsService cache=new bridging.RegistrasiIhsService();
        String dummyRm="TEST-"+java.util.UUID.randomUUID();
        try {
            check(!cache.needsManualReview(dummyRm),"No hold before review");
            cache.requireManualReview(dummyRm);
            check(new bridging.RegistrasiIhsService().needsManualReview(dummyRm),"Review hold survives a new service instance");
            cache.requireManualReview(dummyRm);
            cache.clearManualReview(dummyRm);
            check(!cache.needsManualReview(dummyRm),"Explicit completion releases review hold");
        } finally { cache.clearManualReview(dummyRm); }
        System.out.println("PASS: NIK payload, root ID, mismatch review, masked/wrong NIK, existing search order, invalid responses, contact and marital validation.");
    }
}
