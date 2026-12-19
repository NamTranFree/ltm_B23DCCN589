import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;

public class TCP_NIO2 {
    static void readFull(SocketChannel sc, ByteBuffer b) throws Exception {
        // Đọc liên tiếp cho đến khi bộ đệm được lấp đầy hoàn toàn.
        while (b.hasRemaining()) {
            sc.read(b);
        }
    }

    static String readFrame(SocketChannel sc) throws Exception {
        // Đọc một khung gồm độ dài 4 byte và phần nội dung có độ dài đó.
        ByteBuffer b = ByteBuffer.allocate(4);
        readFull(sc, b);
        b.flip();

        int n = b.getInt();
        b = ByteBuffer.allocate(n);
        readFull(sc, b);
        return new String(b.array());
    }

    static void sendFrame(SocketChannel sc, String str) throws Exception {
        // Gửi chuỗi dưới dạng khung có tiền tố độ dài 4 byte.
        byte[] data = str.getBytes();
        ByteBuffer b = ByteBuffer.allocate(4 + data.length);
        b.putInt(data.length);
        b.put(data);
        b.flip();

        while (b.hasRemaining()) {
            sc.write(b);
        }
    }

    public static void main(String[] args) throws Exception {
        // Mở kết nối đến máy chủ và gửi mã yêu cầu theo giao thức đóng khung NIO.
        SocketChannel sc = SocketChannel.open(new InetSocketAddress("36.50.135.242", 2211));

        sendFrame(sc, "B23DCCNxxx;question-code");

        // Ghép hai khung phản hồi và bỏ ký tự xuống dòng trước khi đọc JSON.
        String res = (readFrame(sc) + readFrame(sc)).replace("\r", "").replace("\n", "");

        // Trích ba trường event, user và ok bằng biểu thức chính quy.
        String event = res.replaceAll(".*\"event\"\\s*:\\s*\"([^\"]+)\".*", "$1");
        String user = res.replaceAll(".*\"user\"\\s*:\\s*\"([^\"]+)\".*", "$1");
        String ok = res.replaceAll(".*\"ok\"\\s*:\\s*(true|false).*", "$1");

        // Chuyển kết quả boolean thành 1/0 và ghép các trường theo định dạng yêu cầu.
        String kq = "event=" + event + ";user=" + user + ";ok=" + (ok.equals("true") ? "1" : "0");

        // Gửi kết quả đã định dạng rồi đóng channel.
        sendFrame(sc, kq);

        sc.close();
    }
}
