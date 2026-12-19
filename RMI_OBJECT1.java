import java.rmi.Naming;
import RMI.ObjectService;
import RMI.TicketSla;

public class RMI_OBJECT1 {
    public static void main(String[] args) throws Exception {
        // Tra cứu dịch vụ RMI quản lý đối tượng TicketSla.
        ObjectService service = (ObjectService) Naming.lookup("rmi://36.50.135.242/RMIObjectService");
        String studentCode = "B23DCCNxxx";
        String qCode = "question-code";

        // Nhận ticket và xác định thời hạn xử lý dựa trên mức độ ưu tiên.
        TicketSla ticket = (TicketSla) service.requestObject(studentCode, qCode);
        String priority = ticket.getPriority();
        int hours = ticket.getOpenedHoursAgo();
        int limit = 72;
        switch (priority) {
            case "CRITICAL": limit = 2; break;
            case "HIGH": limit = 8; break;
            case "MEDIUM": limit = 24; break;
        }
        // Đánh dấu vi phạm nếu ticket đã mở lâu hơn giới hạn của mức ưu tiên.
        ticket.setBreached(hours > limit);
        String action = "MONITOR";
        // Ticket quá hạn được chuyển cấp 1 hoặc cấp 2 tùy mức độ khẩn cấp/thời gian.
        if (ticket.isBreached()) {
            action = priority.equals("CRITICAL") || hours > 96 ? "ESCALATE_L2" : "ESCALATE_L1";
        }
        ticket.setAction(action);

        // Gửi ticket đã cập nhật lại cho dịch vụ.
        service.submitObject(studentCode, qCode, ticket);
    }
}
