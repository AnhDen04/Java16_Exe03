import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class ChatManager {
    //1. Fields — List<Message> lưu toàn bộ tin nhắn
    private List<Message> messageList = new ArrayList<>();

    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    //3.2. Behavior Methods

    //Gửi tin nhắn — tự gán timestamp
    public void sendMessage(String sender, String content) {
        messageList.add(new Message(sender, content));
        System.out.println("Tin nhắn đã được gửi.");
    }

    //Xem toàn bộ lịch sử chat
    public void showHistory() {
        if (messageList.isEmpty()) {
            System.out.println("Chưa có tin nhắn nào.");
            return;
        }
        System.out.println("--- LỊCH SỬ CHAT ---");
        messageList.forEach(System.out::println);
    }

    //Lọc tin nhắn theo người gửi — Streams
    public void filterBySender(String sender) {
        List<Message> filtered = messageList.stream()
                .filter(m -> m.getSender().equalsIgnoreCase(sender))
                .collect(Collectors.toList());

        if (filtered.isEmpty()) {
            System.out.println("Không có tin nhắn nào từ: " + sender);
            return;
        }
        System.out.println("--- TIN NHẮN TỪ: " + sender + " ---");
        filtered.forEach(System.out::println);
    }

    //Lọc tin nhắn theo ngày — Streams + DateTimeParseException
    public void filterByDate(String dateStr) {
        try {
            LocalDate filterDate = LocalDate.parse(dateStr, DATE_FORMATTER);
            List<Message> filtered = messageList.stream()
                    .filter(m -> m.getTimestamp().toLocalDate().equals(filterDate))
                    .collect(Collectors.toList());

            if (filtered.isEmpty()) {
                System.out.println("Không có tin nhắn nào trong ngày: " + dateStr);
                return;
            }
            System.out.println("--- TIN NHẮN NGÀY " + dateStr + " ---");
            filtered.forEach(System.out::println);

        } catch (DateTimeParseException e) {
            System.err.println("Lỗi: Định dạng ngày không hợp lệ! Vui lòng nhập dd/MM/yyyy");
        }
    }

    //=== Input validate methods ===
    public String inputSender(Scanner scanner) {
        System.out.print("Nhập tên người gửi: ");
        do {
            String sender = scanner.nextLine().trim();
            if (!sender.isEmpty()) return sender;
            System.err.println("Lỗi: Tên người gửi không được để trống!");
            System.out.print("Nhập lại: ");
        } while (true);
    }

    public String inputContent(Scanner scanner) {
        System.out.print("Nhập nội dung tin nhắn: ");
        do {
            String content = scanner.nextLine().trim();
            if (!content.isEmpty()) return content;
            System.err.println("Lỗi: Nội dung không được để trống!");
            System.out.print("Nhập lại: ");
        } while (true);
    }
}