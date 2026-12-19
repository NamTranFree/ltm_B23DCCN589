import java.util.ArrayList;
import java.util.List;
import WS.data.DataService;
import WS.data.SoapDataService;

public class WS_DATA1 {
    public static void main(String[] args) throws Exception {
        // Tạo SOAP client và lấy cổng dịch vụ dữ liệu số.
        SoapDataService service = new DataService().getSoapDataServicePort();
        String studentCode = "B23DCCNxxx";
        String qCode = "question-code";

        // Chuyển số nguyên thành chuỗi để sắp xếp theo thứ tự ghép nối lớn nhất.
        List<Integer> a = service.getData(studentCode, qCode);
        List<String> nums = new ArrayList<>();
        for (int x : a) {
            nums.add(String.valueOf(x));
        }
        nums.sort((x, y) -> (y + x).compareTo(x + y));
        String res = String.join("", nums);

        // Gửi chuỗi số tạo được về SOAP service.
        service.submitDataString(studentCode, qCode, res);
    }
}
