import java.rmi.Naming;
import RMI.ByteService;

public class RMI_BYTE2 {
    public static void main(String[] args) throws Exception {
        // Tra cứu dịch vụ RMI để gọi các hàm lấy và gửi dữ liệu byte.
        ByteService service = (ByteService) Naming.lookup("rmi://36.50.135.242/RMIByteService");
        String studentCode = "B23DCCNxxx";
        String qCode = "question-code";

        // Nhận mảng byte cần xử lý từ máy chủ.
        byte[] a = service.requestData(studentCode, qCode);
        int[] count = new int[256];
        // Dịch miền byte -128..127 thành chỉ số 0..255 để đếm tần suất.
        for (byte x : a) {
            count[x + 128]++;
        }

        // Chọn giá trị xuất hiện nhiều nhất; nếu hòa, giữ giá trị gặp trước trong mảng.
        byte value = a[0];
        for (byte x : a) {
            if (count[x + 128] > count[value + 128]) value = x;
        }

        // Gửi lại byte được chọn cùng số lần xuất hiện của nó.
        byte[] res = {value, (byte) count[value + 128]};
        service.submitData(studentCode, qCode, res);
    }
}
