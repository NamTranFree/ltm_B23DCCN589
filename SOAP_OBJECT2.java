import java.util.ArrayList;
import java.util.List;
import WS.object.Customer;
import WS.object.ObjectService;
import WS.object.SoapObjectService;

public class SOAP_OBJECT2 {
    public static void main(String[] args) throws Exception {
        // Tạo SOAP client để gọi dịch vụ quản lý khách hàng.
        SoapObjectService service = new ObjectService().getSoapObjectServicePort();
        String studentCode = "B23DCCNxxx";
        String qCode = "question-code";

        // Lọc khách có ít nhất 6 lần mua và tổng chi tiêu từ 4000 trở lên.
        List<Customer> a = service.requestListCustomer(studentCode, qCode);
        List<Customer> res = new ArrayList<>();
        for (Customer c : a) {
            if (c.getPurchaseCount() >= 6 && c.getTotalSpent() >= 4000) res.add(c);
        }
        // Xếp chi tiêu giảm dần; nếu bằng nhau thì xếp customerId tăng dần.
        res.sort((x, y) -> {
            int cmp = Float.compare(y.getTotalSpent(), x.getTotalSpent());
            return cmp != 0 ? cmp : x.getCustomerId().compareTo(y.getCustomerId());
        });

        // Gửi danh sách khách hàng đã lọc và sắp xếp.
        service.submitListCustomer(studentCode, qCode, res);
    }
}
