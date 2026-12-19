import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.Map;

public class TCP_CHARACTER2 {
    public static void main(String[] args) throws Exception {
        // Kết nối TCP và tạo reader/writer để trao đổi dữ liệu theo từng dòng.
        Socket socket = new Socket("36.50.135.242", 2208);

        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        // Gửi mã yêu cầu; ký tự xuống dòng kết thúc thông điệp.
        bw.write("B23DCCNxxx;question-code\n");
        bw.flush();

        // Đếm chữ cái và chữ số, giữ thứ tự ký tự xuất hiện lần đầu.
        String str = br.readLine();
        Map<Character, Integer> map = new LinkedHashMap<>();
        for (char c : str.toCharArray()){
            if (Character.isLetterOrDigit(c)){
                map.put(c, map.getOrDefault(c, 0)+1);
            }
        }

        // Chỉ tạo kết quả cho các ký tự xuất hiện nhiều hơn một lần.
        String res = "";
        for (char c : map.keySet()){
            if (map.get(c)>1){
                res += c+":"+map.get(c)+",";
            }
        }

        // Gửi chuỗi đếm ký tự về máy chủ, rồi đóng kết nối.
        bw.write(res+"\n");
        bw.flush();
        
        socket.close();
    }
}
