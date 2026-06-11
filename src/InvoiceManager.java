import java.util.ArrayList;

public class InvoiceManager implements Manage<Invoice> {

    private ArrayList<Invoice> invoices = new ArrayList<>();
    public int nextId = 1;

    @Override
    public void add(Invoice invoice) {
        invoices.add(invoice);
        System.out.println("Hóa đơn đã được thêm thành công.");
    }

    @Override
    public void update(int index, Invoice newInvoice) {
        if (index >= 0 && index < invoices.size()) {
            invoices.set(index, newInvoice);
            System.out.println("Hóa đơn đã được sửa thành công.");
        } else {
            System.out.println("Vị trí không hợp lệ!");
        }
    }

    @Override
    public void delete(int index) {
        if (index >= 0 && index < invoices.size()) {
            System.out.println("Hóa đơn đã được xóa thành công !");
            invoices.remove(index);
        } else {
            System.out.println("Vị trí không hợp lệ!");
        }
    }

    @Override
    public void display() {
        if (invoices.isEmpty()) {
            System.out.println("Danh sách hóa đơn trống!");
            return;
        }
        System.out.println("Danh sách hóa đơn:");
        for (int i = 0; i < invoices.size(); i++) {
            System.out.println((i + 1) + ". " + invoices.get(i));
        }
    }

    public int findIndexById(int id) {
        for (int i = 0; i < invoices.size(); i++) {
            if (invoices.get(i).getId() == id) {
                return i;
            }
        }
        return -1;
    }
}