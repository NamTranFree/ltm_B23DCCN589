import WS.character.CharacterService;
import WS.character.SoapCharacterService;

public class SOAP_CHARACTER1 {
    public static void main(String[] args) throws Exception {
        // Tạo SOAP client và lấy cổng dịch vụ xử lý chuỗi ký tự.
        SoapCharacterService service = new CharacterService().getSoapCharacterServicePort();
        String studentCode = "B23DCCNxxx";
        String qCode = "question-code";

        // Nhận chuỗi, đảo ngược thứ tự ký tự rồi gửi kết quả lên SOAP service.
        String s = service.requestString(studentCode, qCode);
        String res = new StringBuilder(s).reverse().toString();

        service.submitString(studentCode, qCode, res);
    }
}
