import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Arrays;

public class TCP_BYTE_RAW1 {
    public static void main(String[] args) throws Exception {
        // Kết nối TCP đến máy chủ và lấy các luồng đọc/ghi dữ liệu thô.
        Socket socket = new Socket("36.50.135.242", 2206);

        OutputStream os = socket.getOutputStream();
        InputStream is = socket.getInputStream();

        // Gửi mã yêu cầu; cần thay các giá trị mẫu bằng mã thật của bài.
        os.write("B23DCCNxxx;question-code".getBytes());

        // Nhận dãy số dạng văn bản, phân tách bằng dấu phẩy.
        byte[] buff = new byte[1024];
        int bytes = is.read(buff);
        String str = new String(buff, 0, bytes);

        String[] a = str.split(",");
        int[] nums = new int[a.length];
        for (int i=0; i<a.length; i++){
            nums[i] = Integer.parseInt(a[i]);
        }
        // Sắp xếp để các hiệu giữa hai số liên tiếp là các ứng viên nhỏ nhất.
        Arrays.sort(nums);

        // Tìm cặp số kề nhau có hiệu nhỏ nhất.
        int min = Integer.MAX_VALUE;
        int numA = 0;
        int numB = 0;
        for (int i=0; i<nums.length-1; i++){
            if (nums[i+1]- nums[i] < min){
                min = nums[i+1]- nums[i];
                numA = nums[i];
                numB = nums[i+1];
            }
        }

        // Gửi hiệu nhỏ nhất và hai số tạo thành cặp đó.
        os.write((min+","+numA+","+numB).getBytes());

        // Đóng socket sau khi hoàn tất trao đổi.
        socket.close();
    }
}
