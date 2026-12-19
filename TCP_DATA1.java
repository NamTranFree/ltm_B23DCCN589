import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;

public class TCP_DATA1 {
    public static void main(String[] args) throws Exception {
        // Kết nối TCP và dùng DataStream để trao đổi kiểu dữ liệu nguyên thủy.
        Socket socket = new Socket("36.50.135.242", 2207);

        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
        DataInputStream dis = new DataInputStream(socket.getInputStream());

        // Gửi mã yêu cầu theo định dạng UTF.
        dos.writeUTF("B23DCCNxxx;question-code");
        dos.flush();

        // Đọc hai số nguyên do máy chủ gửi và tính tổng cùng tích.
        int a = dis.readInt();
        int b = dis.readInt();
        int tong = a+b;
        int tich = a*b;

        // Gửi lần lượt tổng và tích về máy chủ.
        dos.writeInt(tong);
        dos.writeInt(tich);
        dos.flush();
        
        socket.close();
    }
}
