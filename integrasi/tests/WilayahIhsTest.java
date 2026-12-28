import bridging.WilayahIhsService;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.util.List;

/** Offline geographic fixtures only, no patient data or requests to SATUSEHAT. */
public class WilayahIhsTest {
    private static final ObjectMapper JSON=new ObjectMapper();
    private static void check(boolean ok,String message) { if(!ok) throw new AssertionError(message); }
    private static void rejected(String json,WilayahIhsService.Level level,String parent) throws Exception {
        try { WilayahIhsService.parseItems(JSON.readTree(json),level,parent); }
        catch(IOException expected) { return; }
        throw new AssertionError("Invalid administrative data accepted");
    }
    public static void main(String[] args) throws Exception {
        List<WilayahIhsService.Item> rows=WilayahIhsService.parseItems(JSON.readTree(
                "[{\"code\":\"110101\",\"parent_code\":\"1101\",\"bps_code\":\"1103020\",\"name\":\"Kecamatan Uji\"}]"),WilayahIhsService.Level.KECAMATAN,"1101");
        check(rows.size()==1 && "110101".equals(rows.get(0).code),"Must use administrative code, not BPS code");
        check("Kecamatan Uji".equals(rows.get(0).name),"Keep searchable region name");
        rejected("[{\"code\":\"110101\",\"parent_code\":\"1101\",\"name\":\"Uji\"}]",WilayahIhsService.Level.KECAMATAN,"1102");
        rejected("[{\"code\":\"110101\",\"parent_code\":\"1102\",\"name\":\"Uji\"}]",WilayahIhsService.Level.KECAMATAN,"1101");
        rejected("[{\"code\":\"1\",\"parent_code\":\"\",\"name\":\"Internal Khanza\"}]",WilayahIhsService.Level.PROVINSI,"");
        rejected("[{\"code\":\"11\",\"parent_code\":\"\",\"name\":\"\"}]",WilayahIhsService.Level.PROVINSI,"");
        rejected("[{\"code\":\"11\",\"parent_code\":\"\",\"name\":\"A\"},{\"code\":\"11\",\"parent_code\":\"\",\"name\":\"B\"}]",WilayahIhsService.Level.PROVINSI,"");
        rejected("{}",WilayahIhsService.Level.PROVINSI,"");
        System.out.println("PASS: administrative/BPS separation, parent-child consistency, invalid and duplicate region codes.");
    }
}
