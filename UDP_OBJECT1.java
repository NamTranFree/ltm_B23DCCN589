import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

import UDP.Student;

public class UDP_OBJECT1 {
    public static void main(String[] args) throws Exception {
        // Tạo UDP socket và chọn máy chủ nhận yêu cầu.
        DatagramSocket socket = new DatagramSocket();
        InetAddress ip = InetAddress.getByName("36.50.135.242");
        int port = 2209;

        // Gửi mã yêu cầu và nhận gói chứa header 8 byte cùng đối tượng Student.
        byte[] req = ";B23DCCNxxx;question-code".getBytes();
        socket.send(new DatagramPacket(req, req.length, ip, port));

        byte[] buff = new byte[2048];
        DatagramPacket dp = new DatagramPacket(buff, buff.length);
        socket.receive(dp);

        // Bỏ qua header của giao thức rồi giải tuần tự phần payload thành Student.
        ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(dp.getData(), 8, dp.getLength() - 8));
        Student student = (Student) ois.readObject();

        // Chuẩn hóa họ tên theo dạng viết hoa chữ cái đầu mỗi từ.
        String[] words = student.name.toLowerCase().split(" ");

        String name = "";
        for (String w: words){
            name += w.substring(0,1).toUpperCase() + w.substring(1) + " ";
        }
        student.name = name.trim();

        // Tạo email từ từ cuối của họ tên và chữ cái đầu các từ đứng trước.
        String email = words[words.length-1];
        for (int i=0; i<words.length-1; i++){
            email += words[i].charAt(0);
        }
        student.email = email + "@ptit.edu.vn";

        // Giữ nguyên 8 byte header, nối đối tượng đã tuần tự hóa và gửi lại.
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        baos.write(buff, 0, 8);
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(student);
        oos.flush();

        byte[] out = baos.toByteArray();
        socket.send(new DatagramPacket(out, out.length, ip, port));
        
        socket.close();
    }
}
