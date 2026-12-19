import java.io.*;
import java.net.*;
import java.util.*;

/**
 * Khung chuẩn cho bài thi TCP
 * Các bước: 1. Kết nối -> 2. Gửi mã SV -> 3. Nhận dữ liệu -> 4. Xử lý -> 5. Gửi kết quả -> 6. Đóng
 */
public class TCP_Template {
    public static void main(String[] args) {
        try {
            // 1. Khởi tạo kết nối (Thay đổi IP và Port khi có đề)
            String serverIP = "36.50.135.242";
            int port = 2208; 
            Socket socket = new Socket(serverIP, port);
            socket.setSoTimeout(5000); // Tránh treo máy nếu server không phản hồi
            
            System.out.println("Connected to server...");

            // -------------------------------------------------------------------------
            // DẠNG 1: CHARACTER STREAM (Dùng cho chuỗi văn bản, kết thúc bằng \n)
            /*
            BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            
            // Gửi mã sinh viên
            bw.write("B23DCCNxxx;code\n"); 
            bw.flush();
            
            // Nhận dữ liệu
            String line = br.readLine();
            System.out.println("Received: " + line);
            
            // Xử lý logic...
            String result = ""; 
            
            // Gửi kết quả
            bw.write(result + "\n"); 
            bw.flush();
            */
            // -------------------------------------------------------------------------

            // -------------------------------------------------------------------------
            // DẠNG 2: DATA STREAM (Dùng cho kiểu dữ liệu nguyên thủy: int, double, String UTF)
            /*
            DataInputStream dis = new DataInputStream(socket.getInputStream());
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
            
            // Gửi mã sinh viên
            dos.writeUTF("B23DCCNxxx;code");
            dos.flush();
            
            // Nhận dữ liệu (Ví dụ nhận int, UTF)
            // int n = dis.readInt();
            // String s = dis.readUTF();
            
            // Xử lý logic...
            
            // Gửi kết quả
            // dos.writeInt(res);
            // dos.writeUTF(resStr);
            // dos.flush();
            */
            // -------------------------------------------------------------------------

            // -------------------------------------------------------------------------
            // DẠNG 3: OBJECT STREAM (Dùng cho Object, lưu ý phải có class đúng package/tên)
            /*
            ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
            
            // Gửi mã sinh viên
            oos.writeObject("B23DCCNxxx;code");
            oos.flush();
            
            // Nhận đối tượng
            // Object obj = ois.readObject();
            
            // Xử lý logic...
            
            // Gửi kết quả
            // oos.writeObject(obj);
            // oos.flush();
            */
            // -------------------------------------------------------------------------

            // 3. Đóng kết nối
            socket.close();
            System.out.println("Finished.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
