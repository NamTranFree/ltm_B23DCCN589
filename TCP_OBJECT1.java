import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

import TCP.Laptop;

public class TCP_OBJECT1 {
    public static void main(String[] args) throws Exception {
        // Kết nối TCP và tạo luồng đối tượng để nhận/gửi Laptop đã tuần tự hóa.
        Socket socket = new Socket("36.50.135.242", 2209);

        ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
        ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());

        // Gửi mã yêu cầu và nhận đối tượng Laptop từ máy chủ.
        oos.writeObject("B23DCCNxxx;question-code");
        oos.flush();

        Laptop laptop = (Laptop) ois.readObject();

        // Đổi chỗ từ đầu và cuối trong tên laptop nếu tên có nhiều hơn một từ.
        String[] words = laptop.name.split(" ");
        if (words.length>1){
            String temp = words[0];
            words[0] = words[words.length-1];
            words[words.length-1] = temp;
        }
        laptop.name = String.join(" ", words);

        // Đảo thứ tự các chữ số của số lượng laptop.
        laptop.quantity = Integer.parseInt(new StringBuilder(String.valueOf(laptop.quantity)).reverse().toString());

        // Gửi đối tượng Laptop đã cập nhật lại cho máy chủ.
        oos.writeObject(laptop);
        oos.flush();

        socket.close();
    }
}
