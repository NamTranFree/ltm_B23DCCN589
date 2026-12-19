import java.rmi.Naming;
import java.util.ArrayList;
import java.util.List;
import RMI.DataService;

public class RMI_DATA1 {
    public static void main(String[] args) throws Exception {
        // Tra cứu dịch vụ RMI xử lý dữ liệu số.
        DataService service = (DataService) Naming.lookup("rmi://36.50.135.242/RMIDataService");
        String studentCode = "B23DCCNxxx";
        String qCode = "question-code";

        // Nhận dãy số và tìm các đỉnh cục bộ: lớn hơn phần tử liền kề hai bên.
        int[] a = (int[]) service.requestData(studentCode, qCode);
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < a.length; i++) {
            if ((i == 0 || a[i] > a[i - 1]) && (i == a.length - 1 || a[i] > a[i + 1])) {
                // Đổi chỉ số mảng từ 0-based sang vị trí 1-based theo yêu cầu.
                res.add(i + 1);
            }
        }

        // Gửi danh sách vị trí các đỉnh cục bộ cho dịch vụ.
        service.submitData(studentCode, qCode, res);
    }
}
