import java.util.Collections;
import java.util.List;
import WS.character.CharacterService;
import WS.character.SoapCharacterService;

public class WS_CHARACTER1 {
    public static void main(String[] args) throws Exception {
        // Tạo SOAP client và lấy cổng dịch vụ xử lý dữ liệu kiểu ký tự.
        SoapCharacterService service = new CharacterService().getSoapCharacterServicePort();
        String studentCode = "B23DCCNxxx";
        String qCode = "question-code";

        // Nhận danh sách số và xoay các phần tử sang phải theo độ lệch bằng phần tử đầu.
        List<Integer> a = service.requestCharacter(studentCode, qCode);
        Collections.rotate(a, a.get(0));

        // Gửi danh sách sau khi xoay về SOAP service.
        service.submitCharacterCharArray(studentCode, qCode, a);
    }
}
