import java.io.ByteArrayOutputStream;
import java.net.Socket;
import java.util.Arrays;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class TCP_GZIP2 {
    public static void main(String[] args) throws Exception {
        // Kết nối TCP; nội dung gửi/nhận được đóng gói bằng GZIP.
        Socket socket = new Socket("36.50.135.242", 2210);

        // Gửi mã yêu cầu đã nén và kết thúc luồng GZIP để đẩy dữ liệu đi.
        GZIPOutputStream gos = new GZIPOutputStream(socket.getOutputStream());
        gos.write("B23DCCNxxx;question-code\n".getBytes());
        gos.finish();

        // Đọc phản hồi GZIP đến hết dòng hoặc hết luồng.
        GZIPInputStream gis = new GZIPInputStream(socket.getInputStream());
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        int b;
        while ((b = gis.read()) != -1 && b != '\n'){
            baos.write(b);
        }
        String str = baos.toString();

        // Sắp xếp các ký tự trong chuỗi theo thứ tự tăng dần.
        char[] chars = str.toCharArray();
        Arrays.sort(chars);
        String res = new String(chars);

        // Gửi chuỗi đã sắp xếp dưới dạng thông điệp GZIP mới.
        gos = new GZIPOutputStream(socket.getOutputStream());
        gos.write((res+"\n").getBytes());
        gos.finish();

        socket.close();
    }
}