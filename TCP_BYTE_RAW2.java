import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Arrays;

public class TCP_BYTE_RAW2 {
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
        for (int i = 0; i<a.length; i++){
            nums[i] = Integer.parseInt(a[i]);
        }     
        // Sắp xếp bản sao để lấy phần tử đứng thứ hai từ cuối trong thứ tự tăng dần.
        int[] nums2 = nums.clone();
        Arrays.sort(nums2);
        int max2 = nums2[nums2.length - 2];
        String res = max2 + ",";
        // Tìm vị trí xuất hiện đầu tiên của giá trị đó trong dãy ban đầu.
        for (int i = 0; i<nums.length; i++){
            if (nums[i] == max2){
                res += i+"";
                break;
            }
        }

        // Gửi giá trị và vị trí tìm được về máy chủ.
        os.write(res.getBytes());

        // Đóng socket sau khi hoàn tất trao đổi.
        socket.close();

    }
}
