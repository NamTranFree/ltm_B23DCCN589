import java.net.URI;
import java.rmi.Naming;
import RMI.CharacterService;

public class RMI_CHARACTER1 {
    public static void main(String[] args) throws Exception {
        // Tra cứu dịch vụ RMI xử lý dữ liệu kiểu ký tự.
        CharacterService service = (CharacterService) Naming.lookup("rmi://36.50.135.242/RMICharacterService");
        String studentCode = "B23DCCNxxx";
        String qCode = "question-code";

        // Lấy chuỗi từ máy chủ và mã hóa các ký tự theo dạng ASCII an toàn trong URI.
        String s = service.requestCharacter(studentCode, qCode);
        String res = new URI(null, null, s, null).toASCIIString();

        // Gửi chuỗi đã mã hóa trở lại dịch vụ.
        service.submitCharacter(studentCode, qCode, res);
    }
}
