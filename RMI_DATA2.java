import java.rmi.Naming;
import java.util.Arrays;
import java.util.Locale;
import RMI.DataService;

public class RMI_DATA2 {
    public static void main(String[] args) throws Exception {
        // Tra cứu dịch vụ RMI xử lý dữ liệu số.
        DataService service = (DataService) Naming.lookup("rmi://36.50.135.242/RMIDataService");
        String studentCode = "B23DCCNxxx";
        String qCode = "question-code";

        // Nhận chuỗi số phân tách bằng dấu phẩy, rồi chuyển thành mảng số thực.
        String s = (String) service.requestData(studentCode, qCode);
        String[] nums = s.split(",");
        double[] a = new double[nums.length];
        double sum = 0;
        for (int i = 0; i < a.length; i++) {
            a[i] = Double.parseDouble(nums[i]);
            sum += a[i];
        }
        // Tính trung bình và độ lệch chuẩn tổng thể của dãy.
        double avg = sum / a.length;
        double variance = 0;
        for (double x : a) {
            variance += (x - avg) * (x - avg);
        }
        double stddev = Math.sqrt(variance / a.length);
        // Lấy phân vị 95 theo cách xếp hạng gần nhất sau khi sắp xếp tăng dần.
        Arrays.sort(a);
        double p95 = a[(int) Math.ceil(a.length * 0.95) - 1];
        // Dùng Locale.US để dấu thập phân luôn là dấu chấm theo định dạng yêu cầu.
        String res = String.format(Locale.US, "average=%.2f;stddev=%.2f;p95=%.2f", avg, stddev, p95);

        // Gửi chuỗi kết quả đã định dạng về dịch vụ.
        service.submitData(studentCode, qCode, res);
    }
}
