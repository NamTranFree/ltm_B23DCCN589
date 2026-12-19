import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public final class TCP_Fast_Template {
    private static final String SERVER_HOST = "SERVER_IP";
    private static final int SERVER_PORT = 2208;
    private static final String STUDENT_ID = "B23DCCNxxx";
    private static final String TASK_CODE = "TASK_CODE";
    private static final int TIMEOUT_MILLIS = 5000;

    private TCP_Fast_Template() {
    }

    public static void main(String[] args) throws IOException {
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(SERVER_HOST, SERVER_PORT), TIMEOUT_MILLIS);
            socket.setSoTimeout(TIMEOUT_MILLIS);

            try (
                BufferedReader reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8)
                );
                BufferedWriter writer = new BufferedWriter(
                    new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8)
                )
            ) {
                // Kiểm tra đúng định dạng yêu cầu và ký tự xuống dòng theo đề bài.
                writer.write(STUDENT_ID + ";" + TASK_CODE + "\n");
                writer.flush();

                String serverData = reader.readLine();
                if (serverData == null) {
                    throw new EOFException("Server closed the connection before sending data.");
                }

                String answer = solve(serverData);
                writer.write(answer);
                writer.write("\n");
                writer.flush();
            }
        }
    }

    private static String solve(String serverData) {
        // Thay phần này bằng logic xử lý và định dạng kết quả theo đề bài.
        throw new UnsupportedOperationException("Implement solve() after reading the assignment.");
    }
}
