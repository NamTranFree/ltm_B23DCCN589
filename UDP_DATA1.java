import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UDP_DATA1 {
    public static void main(String[] args) throws Exception {
        // Tạo UDP socket và xác định địa chỉ, cổng dịch vụ cần gửi dữ liệu.
        DatagramSocket socket = new DatagramSocket();
        InetAddress ip = InetAddress.getByName("36.50.135.242");
        int port = 2207;

        // Gửi mã yêu cầu theo định dạng mà máy chủ UDP quy định.
        byte[] req = ";B23DCCNxxx;question-code".getBytes();
        socket.send(new DatagramPacket(req, req.length, ip, port));

        // Nhận phản hồi chứa requestId, giới hạn n và danh sách số đã có.
        byte[] buff = new byte[2048];
        DatagramPacket dp = new DatagramPacket(buff, buff.length);
        socket.receive(dp);

        // Đánh dấu các số xuất hiện rồi tìm những số còn thiếu trong đoạn 1..n.
        String[] parts = new String(buff, 0, dp.getLength()).split(";");
        int n = Integer.parseInt(parts[1]);
        boolean[] seen = new boolean[n + 1];
        for (String x : parts[2].split(",")) {
            seen[Integer.parseInt(x)] = true;
        }
        String res = parts[0] + ";";
        for (int i = 1; i <= n; i++) {
            if (!seen[i]) res += i + ",";
        }
        res = res.substring(0, res.length() - 1);

        // Gửi lại requestId kèm danh sách số còn thiếu và đóng socket.
        byte[] out = res.getBytes();
        socket.send(new DatagramPacket(out, out.length, ip, port));

        socket.close();
    }
}
