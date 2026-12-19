import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UDP_STRING1 {
    public static void main(String[] args) throws Exception {
        // Tạo UDP socket và xác định máy chủ xử lý chuỗi.
        DatagramSocket socket = new DatagramSocket();
        InetAddress ip = InetAddress.getByName("36.50.135.242");
        int port = 2208;

        // Gửi mã yêu cầu rồi chờ chuỗi phản hồi từ máy chủ.
        byte[] req = ";B23DCCNxxx;question-code".getBytes();
        socket.send(new DatagramPacket(req, req.length, ip, port));

        byte[] buff = new byte[2048];
        DatagramPacket dp = new DatagramPacket(buff, buff.length);
        socket.receive(dp);

        // Tách requestId và dữ liệu cần xử lý.
        String[] parts = new String(buff, 0, dp.getLength()).split(";");
        String requestId = parts[0];
        String data = parts[1];

        // Đếm số lần xuất hiện của từng ký tự để tìm ký tự có tần suất cao nhất.
        int[] count = new int[256];
        for (char c : data.toCharArray()) {
            count[c]++;
        }

        char maxChar = data.charAt(0);
        for (char c : data.toCharArray()) {
            if (count[c] > count[maxChar]) maxChar = c;
        }

        // Liệt kê vị trí 1-based của mọi lần xuất hiện ký tự được chọn.
        String pos = "";
        for (int i = 0; i < data.length(); i++) {
            if (data.charAt(i) == maxChar) {
                pos += (i + 1) + ",";
            }
        }

        // Gửi requestId, ký tự phổ biến nhất và danh sách vị trí về máy chủ.
        String res = requestId + ";" + maxChar + ":" + pos;

        byte[] out = res.getBytes();
        socket.send(new DatagramPacket(out, out.length, ip, port));

        socket.close();
    }
}
