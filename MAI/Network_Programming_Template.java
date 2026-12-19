import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStreamWriter;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public final class Network_Programming_Template {
    private static final String SERVER_HOST = "SERVER_IP";
    private static final int SERVER_PORT = 2208;
    private static final String STUDENT_ID = "B23DCCNxxx";
    private static final String TASK_CODE = "TASK_CODE";
    private static final int TIMEOUT_MILLIS = 5000;
    private static final int MAX_UDP_PACKET_SIZE = 4096;

    // Chọn sau khi xác định giao thức và kiểu dữ liệu được yêu cầu trong đề.
    // RMI và SOAP/Web Service cần interface hoặc stub được tạo riêng theo đề;
    // hãy dùng mẫu tương ứng trong RMI/ và WS_* thay vì chế độ socket bên dưới.
    private static final Mode MODE = Mode.CHOOSE_AFTER_READING_PROMPT;

    private Network_Programming_Template() {
    }

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        switch (MODE) {
            case TCP_CHARACTER:
                runTcpCharacter();
                break;
            case TCP_DATA:
                runTcpData();
                break;
            case TCP_OBJECT:
                runTcpObject();
                break;
            case UDP_STRING:
                runUdpString();
                break;
            case CHOOSE_AFTER_READING_PROMPT:
                System.out.println("Read the prompt, choose its protocol, then update MODE and placeholders.");
                break;
            default:
                throw new IllegalStateException("Unsupported network mode: " + MODE);
        }
    }

    private static void runTcpCharacter() throws IOException {
        try (Socket socket = openTcpSocket()) {
            try (
                BufferedReader reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8)
                );
                BufferedWriter writer = new BufferedWriter(
                    new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8)
                )
            ) {
                writer.write(STUDENT_ID + ";" + TASK_CODE + "\n");
                writer.flush();

                String input = reader.readLine();
                if (input == null) {
                    throw new EOFException("Server closed the connection before sending data.");
                }
                writer.write(solveCharacter(input));
                writer.write("\n");
                writer.flush();
            }
        }
    }

    private static void runTcpData() throws IOException {
        try (Socket socket = openTcpSocket()) {
            DataInputStream input = new DataInputStream(socket.getInputStream());
            DataOutputStream output = new DataOutputStream(socket.getOutputStream());

            // Thay writeUTF/readUTF bằng đúng kiểu dữ liệu và thứ tự đề bài yêu cầu.
            output.writeUTF(STUDENT_ID + ";" + TASK_CODE);
            output.flush();
            String received = input.readUTF();
            output.writeUTF(solveData(received));
            output.flush();
        }
    }

    private static void runTcpObject() throws IOException, ClassNotFoundException {
        try (Socket socket = openTcpSocket()) {
            // Tạo và flush ObjectOutputStream trước để tránh chờ phần tiêu đề luồng.
            ObjectOutputStream output = new ObjectOutputStream(socket.getOutputStream());
            output.flush();
            ObjectInputStream input = new ObjectInputStream(socket.getInputStream());

            output.writeObject(STUDENT_ID + ";" + TASK_CODE);
            output.flush();
            Object received = input.readObject();
            output.writeObject(solveObject(received));
            output.flush();
        }
    }

    private static void runUdpString() throws IOException {
        InetAddress server = InetAddress.getByName(SERVER_HOST);
        byte[] request = (STUDENT_ID + ";" + TASK_CODE).getBytes(StandardCharsets.UTF_8);

        try (DatagramSocket socket = new DatagramSocket()) {
            socket.setSoTimeout(TIMEOUT_MILLIS);
            socket.send(new DatagramPacket(
                request, request.length, new InetSocketAddress(server, SERVER_PORT)
            ));

            byte[] buffer = new byte[MAX_UDP_PACKET_SIZE];
            DatagramPacket response = new DatagramPacket(buffer, buffer.length);
            socket.receive(response);
            String received = new String(
                response.getData(), response.getOffset(), response.getLength(), StandardCharsets.UTF_8
            );

            byte[] answer = solveUdp(received).getBytes(StandardCharsets.UTF_8);
            socket.send(new DatagramPacket(
                answer, answer.length, response.getSocketAddress()
            ));
        }
    }

    private static Socket openTcpSocket() throws IOException {
        Socket socket = new Socket();
        socket.connect(new InetSocketAddress(SERVER_HOST, SERVER_PORT), TIMEOUT_MILLIS);
        socket.setSoTimeout(TIMEOUT_MILLIS);
        return socket;
    }

    private static String solveCharacter(String input) {
        throw new UnsupportedOperationException("Implement character-stream processing for the prompt.");
    }

    private static String solveData(String input) {
        throw new UnsupportedOperationException("Implement data-stream processing for the prompt.");
    }

    private static Object solveObject(Object input) {
        throw new UnsupportedOperationException("Implement object processing for the prompt.");
    }

    private static String solveUdp(String input) {
        throw new UnsupportedOperationException("Implement UDP processing for the prompt.");
    }

    private enum Mode {
        CHOOSE_AFTER_READING_PROMPT,
        TCP_CHARACTER,
        TCP_DATA,
        TCP_OBJECT,
        UDP_STRING
    }
}
