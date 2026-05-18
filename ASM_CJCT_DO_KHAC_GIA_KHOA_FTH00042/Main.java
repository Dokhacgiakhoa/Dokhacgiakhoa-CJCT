import java.util.Scanner;

/**
 * Lớp điều khiển chính của chương trình tính tam giác.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continueProgram = true;

        // Vòng lặp chính để chạy lại chương trình
        while (continueProgram) {
            Triangle triangle = new Triangle();
            ConsoleUtils.printHeader("CHƯƠNG TRÌNH TÍNH TOÁN THÔNG TIN TAM GIÁC");

            // Nhập liệu và kiểm tra tính hợp lệ của 3 cạnh
            while (true) {
                try {
                    ConsoleUtils.printPrompt("Nhập độ dài cạnh thứ nhất: ");
                    double s1 = Double.parseDouble(scanner.nextLine());
                    
                    ConsoleUtils.printPrompt("Nhập độ dài cạnh thứ hai: ");
                    double s2 = Double.parseDouble(scanner.nextLine());
                    
                    ConsoleUtils.printPrompt("Nhập độ dài cạnh thứ ba: ");
                    double s3 = Double.parseDouble(scanner.nextLine());

                    if (triangle.isValidTriangle(s1, s2, s3)) {
                        triangle.setSide1(s1);
                        triangle.setSide2(s2);
                        triangle.setSide3(s3);
                        break; 
                    } else {
                        ConsoleUtils.printError("3 cạnh không tạo thành tam giác. Hãy thử lại!");
                    }
                } catch (NumberFormatException e) {
                    // Xử lý lỗi nếu nhập sai định dạng số
                    ConsoleUtils.printError("Định dạng không đúng. Hãy nhập số!");
                }
            }

            // Hiển thị kết quả trong khung đẹp
            ConsoleUtils.startBox("KẾT QUẢ TÍNH TOÁN");
            ConsoleUtils.printBoxRow("Phân loại", triangle.getTriangleType(), ConsoleUtils.CYAN);
            ConsoleUtils.printBoxRow("Cạnh A", String.format("%.2f", triangle.getSide1()), ConsoleUtils.GREEN);
            ConsoleUtils.printBoxRow("Cạnh B", String.format("%.2f", triangle.getSide2()), ConsoleUtils.GREEN);
            ConsoleUtils.printBoxRow("Cạnh C", String.format("%.2f", triangle.getSide3()), ConsoleUtils.GREEN);
            ConsoleUtils.printBoxRow("Chu vi", String.format("%.2f", triangle.calculatePerimeter()), ConsoleUtils.YELLOW);
            ConsoleUtils.printBoxRow("Diện tích", String.format("%.2f", triangle.calculateArea()), ConsoleUtils.YELLOW);
            ConsoleUtils.endBox();

            // Hỏi người dùng có muốn tiếp tục hay thoát
            ConsoleUtils.printPrompt("\nBạn có muốn làm tiếp không? (Y/N): ");
            String choice = scanner.nextLine().trim().toLowerCase();
            if (!choice.equals("y")) {
                continueProgram = false;
                ConsoleUtils.printSuccess("\nKết thúc chương trình. Tạm biệt!");
            }
        }
        scanner.close();
    }
}
