import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

import TCP.Customer;

public class TCP_OBJECT2 {
    public static void main(String[] args) throws Exception {
        // Kết nối TCP và tạo luồng đối tượng để nhận/gửi Customer đã tuần tự hóa.
        Socket socket = new Socket("36.50.135.242", 2209);

        ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
        ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());

        // Gửi mã yêu cầu và nhận đối tượng khách hàng từ máy chủ.
        oos.writeObject("B23DCCNxxx;question-code");
        oos.flush();

        Customer customer = (Customer) ois.readObject();
        // Đưa họ lên trước, viết hoa họ và viết hoa chữ cái đầu của các phần tên.
        String[] words = customer.name.split(" ");
        String lastName = words[words.length-1].toUpperCase();
        String firstName = "";
        for (int i=0; i< words.length-1; i++){
            firstName += Character.toUpperCase(words[i].charAt(0)) + words[i].substring(1).toLowerCase() +" ";
        }
        customer.name =  lastName+", "+ firstName.trim();

        // Đổi ngày sinh từ yyyy-MM-dd sang MM/dd/yyyy.
        String[] dob = customer.dayOfBirth.split("-");
        customer.dayOfBirth = dob[1]+"/"+dob[0]+"/"+dob[2];
        
        // Tạo username bằng chữ cái đầu các phần tên, theo sau là họ.
        String user = "";
        for (int i=0; i<words.length-1; i++){
            user+= words[i].charAt(0);
        }
        user += words[words.length-1];
        customer.userName = user.toLowerCase();

        // Gửi khách hàng đã cập nhật lại cho máy chủ.
        oos.writeObject(customer);
        oos.flush();

        socket.close();
    }
}
