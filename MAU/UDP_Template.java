import java.io.*;
import java.net.*;
import java.util.*;

/**
 * Khung chuẩn cho bài thi UDP
 * Gồm 3 dạng: Xử lý String, Xử lý Data (số), và Xử lý Object qua byte[]
 */
public class UDP_Template {
    public static void main(String[] args) {
        try {
            // 1. Cấu hình kết nối
            String serverIP = "36.50.135.242";
            int port = 2207; 
            DatagramSocket socket = new DatagramSocket();
            InetAddress ip = InetAddress.getByName(serverIP);
            
            // -------------------------------------------------------------------------
            // DẠNG 1: XỬ LÝ STRING (Phổ biến nhất)
            /*
            // Gửi mã sinh viên
            String code = ";B23DCCNxxx;ABC123";
            byte[] sendData = code.getBytes();
            socket.send(new DatagramPacket(sendData, sendData.length, ip, port));

            // Nhận dữ liệu
            byte[] receiveData = new byte[2048];
            DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
            socket.receive(receivePacket);
            String input = new String(receivePacket.getData(), 0, receivePacket.getLength()).trim();
            
            // Xử lý logic... ví dụ tách chuỗi "requestID;n1,n2,n3"
            String[] parts = input.split(";");
            String requestID = parts[0];
            // ... logic
            
            // Gửi lại: thường format là "requestID;ketqua"
            String result = requestID + ";processed_data";
            byte[] finalData = result.getBytes();
            socket.send(new DatagramPacket(finalData, finalData.length, ip, port));
            */
            // -------------------------------------------------------------------------

            // -------------------------------------------------------------------------
            // DẠNG 2: XỬ LÝ DỮ LIỆU SỐ (Dùng DataInputStream/OutputStream qua byte[])
            /*
            // Gửi mã sinh viên
            String code = ";B23DCCNxxx;DAT456";
            socket.send(new DatagramPacket(code.getBytes(), code.length(), ip, port));

            // Nhận dữ liệu
            byte[] buffer = new byte[2048];
            DatagramPacket dpReceive = new DatagramPacket(buffer, buffer.length);
            socket.receive(dpReceive);

            // Dùng DataInputStream để đọc số từ byte nhận được
            ByteArrayInputStream bais = new ByteArrayInputStream(dpReceive.getData());
            DataInputStream dis = new DataInputStream(bais);
            
            // Ví dụ đề gửi: 08 byte đầu là requestId, sau đó là n số nguyên
            // String reqID = dis.readUTF(); 
            // int n = dis.readInt();

            // Gửi lại kết quả dùng DataOutputStream
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            DataOutputStream dos = new DataOutputStream(baos);
            // dos.writeUTF(reqID);
            // dos.writeInt(ketqua);
            
            byte[] finalBytes = baos.toByteArray();
            socket.send(new DatagramPacket(finalBytes, finalBytes.length, ip, port));
            */
            // -------------------------------------------------------------------------

            // -------------------------------------------------------------------------
            // DẠNG 3: XỬ LÝ ĐỐI TƯỢNG (Object qua UDP)
            /*
            // Gửi mã sinh viên
            String code = ";B23DCCNxxx;OBJ789";
            socket.send(new DatagramPacket(code.getBytes(), code.length(), ip, port));

            // Nhận byte[] và chuyển thành Object
            byte[] objBuf = new byte[2048];
            DatagramPacket dpObj = new DatagramPacket(objBuf, objBuf.length);
            socket.receive(dpObj);

            ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(dpObj.getData()));
            // Student student = (Student) ois.readObject();
            
            // Logic xử lý object...

            // Gửi lại Object
            ByteArrayOutputStream baosObj = new ByteArrayOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(baosObj);
            // oos.writeObject(student);
            // oos.flush();
            
            byte[] finalObjBytes = baosObj.toByteArray();
            socket.send(new DatagramPacket(finalObjBytes, finalObjBytes.length, ip, port));
            */
            // -------------------------------------------------------------------------

            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
