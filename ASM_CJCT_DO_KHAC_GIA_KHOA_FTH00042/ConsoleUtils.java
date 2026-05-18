/**
 * Tiện ích hiển thị Console (màu sắc, khung hình).
 */
public class ConsoleUtils {
    // Mã màu ANSI
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String CYAN = "\u001B[36m";

    // In tiêu đề trang trí
    public static void printHeader(String title) {
        System.out.println(CYAN + "\n=======================================================");
        System.out.printf("|| %-50s ||\n", title);
        System.out.println("=======================================================" + RESET);
    }

    // In thông báo lỗi (Đỏ)
    public static void printError(String message) {
        System.out.println(RED + "=> Lỗi: " + message + RESET);
    }

    // In thông báo thành công (Xanh lá)
    public static void printSuccess(String message) {
        System.out.println(GREEN + message + RESET);
    }

    // In nhãn nhập liệu (Vàng)
    public static void printPrompt(String message) {
        System.out.print(YELLOW + message + RESET);
    }

    // Vẽ đầu khung bảng
    public static void startBox(String title) {
        System.out.println(GREEN + "\n+-------------------------------------------------------+");
        System.out.printf("| %-53s |\n", centerText(title, 53));
        System.out.println("+-------------------------------------------------------+");
    }

    // In dòng nội dung trong bảng
    public static void printBoxRow(String label, String value, String valueColor) {
        System.out.printf(GREEN + "| %-20s : " + valueColor + "%-30s" + GREEN + " |\n", label, value);
    }

    // Vẽ đáy khung bảng
    public static void endBox() {
        System.out.println("+-------------------------------------------------------+" + RESET);
    }

    // Hàm căn giữa chữ
    private static String centerText(String text, int width) {
        int padding = (width - text.length()) / 2;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < padding; i++) sb.append(" ");
        sb.append(text);
        while (sb.length() < width) sb.append(" ");
        return sb.toString();
    }
}
