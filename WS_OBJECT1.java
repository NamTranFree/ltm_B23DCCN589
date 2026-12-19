import java.util.List;
import WS.object.EmployeeY;
import WS.object.ObjectService;
import WS.object.SoapObjectService;

public class WS_OBJECT1 {
    public static void main(String[] args) throws Exception {
        // Tạo SOAP client và lấy cổng dịch vụ xử lý đối tượng.
        SoapObjectService service = new ObjectService().getSoapObjectServicePort();
        String studentCode = "B23DCCNxxx";
        String qCode = "question-code";

        // Nhận danh sách nhân viên Y và sắp xếp theo ngày bắt đầu làm việc tăng dần.
        List<EmployeeY> a = service.requestListEmployeeY(studentCode, qCode);
        a.sort((x, y) -> x.getStartDate().toGregorianCalendar().compareTo(y.getStartDate().toGregorianCalendar()));

        // Gửi danh sách nhân viên đã sắp xếp về dịch vụ.
        service.submitListEmployeeY(studentCode, qCode, a);
    }
}
