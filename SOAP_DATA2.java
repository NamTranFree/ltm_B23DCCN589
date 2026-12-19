import java.util.List;
import WS.data.DataService;
import WS.data.SoapDataService;

public class SOAP_DATA2 {
    public static void main(String[] args) throws Exception {
        // Tạo SOAP client và lấy cổng dịch vụ dữ liệu số.
        SoapDataService service = new DataService().getSoapDataServicePort();
        String studentCode = "B23DCCNxxx";
        String qCode = "question-code";

        // Nhận dãy số, đồng thời đếm số nguyên tố và tính checksum có trọng số vị trí.
        List<Integer> a = service.getData(studentCode, qCode);
        int primeCount = 0;
        long checksum = 0;
        for (int i = 0; i < a.size(); i++) {
            int n = a.get(i);
            boolean prime = n >= 2;
            // Chỉ thử ước đến căn bậc hai; phép chia tránh tràn khi so sánh j*j.
            for (int j = 2; j <= n / j; j++) {
                if (n % j == 0) {
                    prime = false;
                    break;
                }
            }
            if (prime) primeCount++;
            checksum += (i + 1L) * n;
        }
        // Giới hạn checksum trong 5 chữ số cuối và ghép với số lượng số nguyên tố.
        String res = "primeCount=" + primeCount + ";checksum=" + checksum % 100000;

        // Gửi chuỗi kết quả về SOAP service.
        service.submitDataString(studentCode, qCode, res);
    }
}
