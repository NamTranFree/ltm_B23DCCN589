import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;

public class TCP_NIO1 {
    static void readFull(SocketChannel sc, ByteBuffer b) throws Exception {
        // Đọc liên tiếp cho đến khi bộ đệm được lấp đầy hoàn toàn.
        while (b.hasRemaining()) {
            sc.read(b);
        }
    }

    static String readFrame(SocketChannel sc) throws Exception {
        // Khung dữ liệu bắt đầu bằng độ dài 4 byte, tiếp theo là nội dung tương ứng.
        ByteBuffer b = ByteBuffer.allocate(4);
        readFull(sc, b);
        b.flip();

        int n = b.getInt();
        b = ByteBuffer.allocate(n);
        readFull(sc, b);
        return new String(b.array());
    }

    static void sendFrame(SocketChannel sc, String str) throws Exception {
        // Mã hóa chuỗi thành byte và gửi kèm độ dài 4 byte ở đầu khung.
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
        // Mở kết nối TCP không chặn ở mức SocketChannel đến cổng NIO của máy chủ.
        SocketChannel sc = SocketChannel.open(new InetSocketAddress("36.50.135.242", 2211));

        // Gửi mã yêu cầu, sau đó ghép ba khung phản hồi thành nội dung HTTP.
        sendFrame(sc, "B23DCCNxxx;question-code");

        String http = readFrame(sc) + readFrame(sc) + readFrame(sc);
        String[] lines = http.split("\r\n");
        // Tách phương thức và đường dẫn ở dòng đầu tiên của HTTP request.
        String[] first = lines[0].split(" ");
        String host = "";

        // Tìm header Host để đưa vào kết quả.
        for (String s : lines) {
            if (s.toLowerCase().startsWith("host:")) {
                host = s.substring(5).trim();
                break;
            }
        }

        // Gửi lại phương thức, đường dẫn và host theo định dạng phân tách bằng dấu chấm phẩy.
        sendFrame(sc, first[0] + ";" + first[1] + ";" + host);

        sc.close();
    }
}
