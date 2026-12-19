import java.io.ByteArrayOutputStream;
import java.net.Socket;
import java.util.Base64;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class TCP_GZIP1 {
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

        // Đảo chuỗi nhận được rồi mã hóa bản đảo ngược thành Base64.
        String reversed = new StringBuilder(str).reverse().toString();
        String base64 = Base64.getEncoder().encodeToString(reversed.getBytes());

        // Gửi chuỗi đảo ngược và Base64 của nó trong một thông điệp GZIP mới.
        gos = new GZIPOutputStream(socket.getOutputStream());
        gos.write((reversed+"|"+base64+"\n").getBytes());
        gos.finish();

        socket.close();
    }
}