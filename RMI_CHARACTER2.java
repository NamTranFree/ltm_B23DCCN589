import java.rmi.Naming;
import RMI.CharacterService;

public class RMI_CHARACTER2 {
    public static void main(String[] args) throws Exception {
        // Tra cứu dịch vụ RMI xử lý dữ liệu kiểu ký tự.
        CharacterService service = (CharacterService) Naming.lookup("rmi://36.50.135.242/RMICharacterService");
        String studentCode = "B23DCCNxxx";
        String qCode = "question-code";

        // Nhận số cần đổi sang chữ số La Mã.
        int n = Integer.parseInt(service.requestCharacter(studentCode, qCode));
        // Bảng giá trị được sắp xếp giảm dần để áp dụng cách đổi tham lam.
        int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] roman = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        String res = "";
        // Trừ lần lượt giá trị lớn nhất có thể và ghép ký hiệu La Mã tương ứng.
        for (int i = 0; i < values.length; i++) {
            while (n >= values[i]) {
                res += roman[i];
                n -= values[i];
            }
        }

        // Gửi kết quả chuyển đổi về máy chủ.
        service.submitCharacter(studentCode, qCode, res);
    }
}
