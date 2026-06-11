import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InvoiceManager manager = new InvoiceManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMenu();
            int choice = getValidChoice(scanner);

            switch (choice) {
                case 1:
                    addInvoice(manager, scanner);
                    break;
                case 2:
                    updateInvoice(manager, scanner);
                    break;
                case 3:
                    deleteInvoice(manager, scanner);
                    break;
                case 4:
                    manager.display();
                    break;
                case 5:
                    System.out.println("Cảm ơn bạn đã sử dụng chương trình!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n************** MENU QUẢN LÝ HÓA ĐƠN **************");
        System.out.println("1. Thêm hóa đơn");
        System.out.println("2. Sửa hóa đơn");
        System.out.println("3. Xóa hóa đơn");
        System.out.println("4. Hiển thị danh sách hóa đơn");
        System.out.println("5. Thoát");
        System.out.print("Lựa chọn của bạn: ");
    }

    private static int getValidChoice(Scanner scanner) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.print("Vui lòng nhập số: ");
            }
        }
    }

    private static void addInvoice(InvoiceManager manager, Scanner scanner) {
        System.out.print("Nhập mã hóa đơn: ");
        String code = scanner.nextLine();

        double amount;
        while (true) {
            System.out.print("Nhập số tiền: ");
            try {
                amount = Double.parseDouble(scanner.nextLine());
                if (amount >= 0) break;
                else System.out.println("Vui lòng nhập số thực >= 0 !");
            } catch (Exception e) {
                System.out.println("Vui lòng nhập số!");
            }
        }

        Invoice invoice = new Invoice(manager.nextId++, code, amount);  // Lưu ý: nextId cần public hoặc thêm getter
        manager.add(invoice);
    }

    private static void updateInvoice(InvoiceManager manager, Scanner scanner) {
        manager.display();
        System.out.print("Nhập id hóa đơn cần sửa: ");
        int id = Integer.parseInt(scanner.nextLine());

        int index = manager.findIndexById(id);
        if (index == -1) {
            System.out.println("Không tìm thấy hóa đơn!");
            return;
        }

        System.out.print("Nhập mã hóa đơn mới: ");
        String newCode = scanner.nextLine();

        double newAmount;
        while (true) {
            System.out.print("Nhập số tiền mới: ");
            try {
                newAmount = Double.parseDouble(scanner.nextLine());
                if (newAmount >= 0) break;
                else System.out.println("Vui lòng nhập số thực >= 0 !");
            } catch (Exception e) {
                System.out.println("Vui lòng nhập số!");
            }
        }

        Invoice updated = new Invoice(id, newCode, newAmount);
        manager.update(index, updated);
    }

    private static void deleteInvoice(InvoiceManager manager, Scanner scanner) {
        manager.display();
        System.out.print("Nhập id hóa đơn cần xóa: ");
        int id = Integer.parseInt(scanner.nextLine());

        int index = manager.findIndexById(id);
        if (index == -1) {
            System.out.println("Không tìm thấy hóa đơn nào có id = " + id);
            return;
        }

        manager.delete(index);
    }
}