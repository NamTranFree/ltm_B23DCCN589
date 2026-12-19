import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import UDP.Customer;

public class UDP_OBJECT2 {
    public static void main(String[] args) throws Exception {
        // Tạo UDP socket và chọn máy chủ nhận yêu cầu.
        DatagramSocket socket = new DatagramSocket();
        InetAddress ip = InetAddress.getByName("36.50.135.242");
        int port = 2209;

        // Gửi mã yêu cầu và nhận gói chứa header 8 byte cùng đối tượng Customer.
        byte[] req = ";B23DCCNxxx;question-code".getBytes();
        socket.send(new DatagramPacket(req, req.length, ip, port));

        byte[] buff = new byte[2048];
        DatagramPacket dp = new DatagramPacket(buff, buff.length);
        socket.receive(dp);

        // Bỏ qua header của giao thức rồi giải tuần tự phần payload thành Customer.
        ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(dp.getData(), 8, dp.getLength() - 8));
        Customer customer = (Customer) ois.readObject();

        // Tách họ tên thành các từ ở dạng chữ thường để chuẩn hóa đồng nhất.
        String[] words = customer.name.toLowerCase().split(" ");

        // Đưa họ lên trước, viết hoa họ và viết hoa chữ cái đầu các tên còn lại.
        String lastName = words[words.length - 1].toUpperCase();
        String firstName = "";
        String user = "";
        for (int i=0; i<words.length - 1; i++){
            firstName += Character.toUpperCase(words[i].charAt(0)) + words[i].substring(1) + " ";
            user += words[i].charAt(0);
        }
        customer.name = lastName + ", " + firstName.trim();

        // Đổi ngày sinh từ yyyy-MM-dd sang MM/dd/yyyy.
        String[] dob = customer.dayOfBirth.split("-");
        customer.dayOfBirth = dob[1] + "/" + dob[0] + "/" + dob[2];

        // Tạo username bằng chữ cái đầu các từ đứng trước, nối với từ cuối cùng.
        customer.userName = user + words[words.length - 1];

        // Giữ nguyên header, nối đối tượng đã tuần tự hóa và gửi phản hồi.
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        baos.write(buff, 0, 8);
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(customer);
        oos.flush();

        byte[] out = baos.toByteArray();
        socket.send(new DatagramPacket(out, out.length, ip, port));

        socket.close();
    }
}
