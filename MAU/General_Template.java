import java.io.*;
import java.net.*;
import java.util.*;

/**
 * Khung chuẩn cho bài thi UDP và các hàm xử lý nhanh thường gặp trong lập trình mạng
 */
public class General_Template {
    public static void main(String[] args) {
        try {
            // --- MẪU UDP (DatagramSocket) ---
            String serverIP = "36.50.135.242"; // Thay đổi theo đề
            int port = 2207;                   // Thay đổi theo đề
            DatagramSocket socket = new DatagramSocket();
            InetAddress serverAddr = InetAddress.getByName(serverIP);

            // 1. Gửi mã sinh viên (Format: ;B19DCCNxxx;MãĐề)
            String msg = ";B23DCCNxxx;question-code";
            byte[] sendData = msg.getBytes();
            socket.send(new DatagramPacket(sendData, sendData.length, serverAddr, port));

            // 2. Nhận dữ liệu
            byte[] receiveData = new byte[2048];
            DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
            socket.receive(receivePacket);
            
            // Chuyển byte[] sang String (nếu đề là String)
            String input = new String(receivePacket.getData(), 0, receivePacket.getLength()).trim();
            System.out.println("Received: " + input);

            // 3. XỬ LÝ LOGIC (Ví dụ tách chuỗi)
            // String[] parts = input.split(";");
            String result = ""; 
            
            // 4. Gửi lại kết quả
            byte[] finalData = result.getBytes();
            socket.send(new DatagramPacket(finalData, finalData.length, serverAddr, port));
            
            socket.close();
            System.out.println("Finished.");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // --- CÁC HÀM TIỆN ÍCH THƯỜNG DÙNG ĐỂ COPY NHANH ---
    
    // 1. Tìm ký tự xuất hiện nhiều nhất/đếm tần suất
    public static void basicProcess(String s) {
        Map<Character, Integer> map = new HashMap<>();
        for(char c : s.toCharArray()) map.put(c, map.getOrDefault(c, 0) + 1);
    }

    // 2. Kiểm tra số nguyên tố
    public static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) if (n % i == 0) return false;
        return true;
    }

    // 3. Ước chung lớn nhất (GCD)
    public static int gcd(int a, int b) {
        while (b != 0) { int t = a % b; a = b; b = t; }
        return a;
    }

    // 4. Đảo ngược chuỗi/số
    public static String reverse(String s) {
        return new StringBuilder(s).reverse().toString();
    }
}
