import java.util.Arrays;
import java.util.List;
import WS.data.DataService;
import WS.data.SoapDataService;

public class SOAP_DATA1 {
    public static void main(String[] args) throws Exception {
        // Tạo SOAP client và lấy cổng dịch vụ dữ liệu số.
        SoapDataService service = new DataService().getSoapDataServicePort();
        String studentCode = "B23DCCNxxx";
        String qCode = "question-code";

        // Đếm số chẵn; số lẻ là tổng số phần tử trừ đi số chẵn.
        List<Integer> a = service.getData(studentCode, qCode);
        int even = 0;
        for (int x : a) {
            if (x % 2 == 0) even++;
        }
        List<String> res = Arrays.asList("EVEN=" + even, "ODD=" + (a.size() - even));

        // Gửi hai kết quả dưới dạng danh sách chuỗi.
        service.submitDataStringArray(studentCode, qCode, res);
    }
}
