import WS.object.ObjectService;
import WS.object.ProductY;
import WS.object.SoapObjectService;

public class SOAP_OBJECT1 {
    public static void main(String[] args) throws Exception {
        // Tạo SOAP client để gọi dịch vụ xử lý sản phẩm.
        SoapObjectService service = new ObjectService().getSoapObjectServicePort();
        String studentCode = "B23DCCNxxx";
        String qCode = "question-code";

        // Nhận sản phẩm và tính giá sau khi cộng thuế rồi trừ phần trăm giảm giá.
        ProductY product = service.requestProductY(studentCode, qCode);
        float price = product.getPrice() * (1 + product.getTaxRate() / 100) * (1 - product.getDiscount() / 100);
        product.setFinalPrice(price);

        // Gửi lại đối tượng sản phẩm đã có giá cuối cùng.
        service.submitProductY(studentCode, qCode, product);
    }
}
