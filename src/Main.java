import java.util.Scanner;

public class Main {
    private static ChatManager manager = new ChatManager();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== ỨNG DỤNG CHAT =====");
            System.out.println("1. Gửi tin nhắn");
            System.out.println("2. Xem lịch sử chat");
            System.out.println("3. Lọc tin nhắn theo người gửi");
            System.out.println("4. Lọc tin nhắn theo ngày");
            System.out.println("0. Thoát");
            System.out.print("Lựa chọn: ");
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.err.println("Lỗi: Nhập số từ 0 đến 4!");
                choice = -1;
                continue;
            }
            switch (choice) {
                case 1:
                    System.out.println("\n--- GỬI TIN NHẮN ---");
                    String sender = manager.inputSender(scanner);
                    String content = manager.inputContent(scanner);
                    manager.sendMessage(sender, content);
                    break;
                case 2:
                    manager.showHistory();
                    break;
                case 3:
                    System.out.println("\n--- LỌC THEO NGƯỜI GỬI ---");
                    System.out.print("Nhập tên người gửi cần lọc: ");
                    String filterSender = scanner.nextLine().trim();
                    manager.filterBySender(filterSender);
                    break;
                case 4:
                    System.out.println("\n--- LỌC THEO NGÀY ---");
                    System.out.print("Nhập ngày cần lọc (dd/MM/yyyy): ");
                    String dateStr = scanner.nextLine().trim();
                    manager.filterByDate(dateStr);
                    break;
                case 0:
                    System.out.println("Thoát. Tạm biệt!");
                    break;
                default:
                    System.err.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
        scanner.close();
    }
}