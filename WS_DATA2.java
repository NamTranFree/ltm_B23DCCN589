import java.util.List;
import WS.data.DataService;
import WS.data.SoapDataService;

public class WS_DATA2 {
    public static void main(String[] args) throws Exception {
        // Tạo SOAP client và lấy cổng dịch vụ dữ liệu số.
        SoapDataService service = new DataService().getSoapDataServicePort();
        String studentCode = "B23DCCNxxx";
        String qCode = "question-code";

        // Nhận dãy số và tính tổng tất cả phần tử.
        List<Integer> a = service.getData(studentCode, qCode);
        int sum = 0;
        for (int x : a) {
            sum += x;
        }

        // Gửi tổng về SOAP service dưới dạng số nguyên.
        service.submitDataInt(studentCode, qCode, sum);
    }
}
