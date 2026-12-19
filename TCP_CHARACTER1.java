import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class TCP_CHARACTER1 {
    public static void main(String[] args) throws Exception {
        // Kết nối TCP và tạo reader/writer để trao đổi dữ liệu theo từng dòng.
        Socket socket = new Socket("36.50.135.242", 2208);

        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        // Gửi mã yêu cầu; ký tự xuống dòng kết thúc thông điệp.
        bw.write("B23DCCNxxx;question-code\n");
        bw.flush();

        // Lọc các địa chỉ kết thúc bằng .edu từ danh sách máy chủ trả về.
        String str = br.readLine();
        List<String> edu = new ArrayList<>();
        String[] a = str.split(", ");
        for (String s : a){
            if (s.endsWith(".edu")){
                edu.add(s);
            }
        }
        String res = String.join(", ", edu);

        // Gửi lại các địa chỉ đã lọc, rồi đóng kết nối.
        bw.write(res +"\n");
        bw.flush();

        socket.close();
    }
}
