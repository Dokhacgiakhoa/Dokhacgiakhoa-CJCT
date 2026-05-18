import java.util.Scanner;

/**
 * Lớp khởi chạy hệ thống quản lý kho hàng.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continueProgram = true;

        // Vòng lặp chính để thao tác nhiều sản phẩm
        while (continueProgram) {
            Product product = new Product();
            ConsoleUtils.printHeader("HỆ THỐNG QUẢN LÝ KHO HÀNG (INVENTORY)");

            // Nhập thông tin sản phẩm
            try {
                ConsoleUtils.printPrompt("Nhập mã sản phẩm (ID): ");
                product.setId(Integer.parseInt(scanner.nextLine()));

                ConsoleUtils.printPrompt("Nhập tên sản phẩm: ");
                product.setName(scanner.nextLine());

                ConsoleUtils.printPrompt("Nhập tên tệp ảnh: ");
                product.setThumbnail(scanner.nextLine());

                ConsoleUtils.printPrompt("Nhập đơn giá: ");
                product.setPrice(Double.parseDouble(scanner.nextLine()));

                ConsoleUtils.printPrompt("Nhập số lượng tồn kho: ");
                product.setQty(Integer.parseInt(scanner.nextLine()));

                ConsoleUtils.printPrompt("Nhập mô tả: ");
                product.setDescription(scanner.nextLine());

                // Hiển thị thông tin vừa nhập
                product.displayInfo();

                // Thực hiện đặt mua hàng
                ConsoleUtils.printPrompt("\nSố lượng muốn đặt mua? ");
                int orderQty = Integer.parseInt(scanner.nextLine());

                if (orderQty <= 0) {
                    ConsoleUtils.printError("Số lượng đặt phải > 0.");
                } else {
                    // Kiểm tra và xử lý đặt hàng
                    if (product.checkAvailability(orderQty)) {
                        double total = product.placeOrder(orderQty);
                        
                        ConsoleUtils.startBox("HÓA ĐƠN THANH TOÁN");
                        ConsoleUtils.printBoxRow("Thành tiền", String.format("%,.0f VNĐ", total), ConsoleUtils.YELLOW);
                        ConsoleUtils.printBoxRow("Kho còn lại", String.valueOf(product.getQty()), ConsoleUtils.GREEN);
                        ConsoleUtils.endBox();
                    } else {
                        ConsoleUtils.printError("Kho không đủ hàng (Hiện còn: " + product.getQty() + ").");
                    }
                }

            } catch (NumberFormatException e) {
                // Xử lý lỗi nếu nhập sai định dạng số
                ConsoleUtils.printError("Lỗi: Hãy nhập đúng con số!");
            }

            // Hỏi tiếp tục hoặc dừng
            ConsoleUtils.printPrompt("\nBạn có muốn làm tiếp không? (Y/N): ");
            String choice = scanner.nextLine().trim().toLowerCase();
            if (!choice.equals("y")) {
                continueProgram = false;
                ConsoleUtils.printSuccess("\nKết thúc hệ thống. Tạm biệt!");
            }
        }
        scanner.close();
    }
}
