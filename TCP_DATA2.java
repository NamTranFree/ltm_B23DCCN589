import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;

public class TCP_DATA2 {
    public static void main(String[] args) throws Exception {
        // Kết nối TCP và dùng DataStream để trao đổi kiểu dữ liệu nguyên thủy.
        Socket socket = new Socket("36.50.135.242", 2207);

        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
        DataInputStream dis = new DataInputStream(socket.getInputStream());

        // Gửi mã yêu cầu, sau đó nhận chuỗi cần mã hóa và độ dịch.
        dos.writeUTF("B23DCCNxxx;question-code");
        dos.flush();

        String input = dis.readUTF();
        int n = dis.readInt();
        String res = "";
        
        // System.out.println(input);
        // System.out.println(n);
        // Dịch từng ký tự chữ theo độ lệch n; giữ nguyên các ký tự không phải chữ.
        for (char c : input.toCharArray()){
            if (Character.isAlphabetic(c)){
                res += (char) ((c-'A'+n)%26 + 'A');
            }
            else res += c;
        }
        // Gửi chuỗi đã xử lý về máy chủ.
        dos.writeUTF(res);
        dos.flush();
        
        socket.close();
    }
}
