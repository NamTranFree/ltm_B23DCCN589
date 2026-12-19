import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import WS.character.CharacterService;
import WS.character.SoapCharacterService;

public class SOAP_CHARACTER2 {
    public static void main(String[] args) throws Exception {
        // Tạo SOAP client và lấy cổng dịch vụ xử lý chuỗi ký tự.
        SoapCharacterService service = new CharacterService().getSoapCharacterServicePort();
        String studentCode = "B23DCCNxxx";
        String qCode = "question-code";

        // Nhận danh sách log và thay các trường nhạy cảm bằng nhãn ẩn danh.
        List<String> a = service.requestStringArray(studentCode, qCode);
        for (int i = 0; i < a.size(); i++) {
            String s = a.get(i).replaceAll("email=\\S+", "email=[EMAIL]")
                    .replaceAll("phone=\\S+", "phone=[PHONE]")
                    .replaceAll("token=\\S+", "token=[TOKEN]");
            a.set(i, s);
        }
        // Sắp xếp theo thứ tự mức độ: ERROR trước WARN, cuối cùng là INFO.
        List<String> levels = Arrays.asList("ERROR", "WARN", "INFO");
        a.sort(Comparator.comparingInt(s -> levels.indexOf(s.split(" ")[0])));

        // Gửi danh sách log đã ẩn thông tin và sắp xếp.
        service.submitStringArray(studentCode, qCode, a);
    }
}
