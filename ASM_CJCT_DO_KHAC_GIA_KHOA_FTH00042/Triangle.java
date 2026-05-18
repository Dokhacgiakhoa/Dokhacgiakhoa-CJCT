/**
 * Lớp quản lý dữ liệu và logic của hình tam giác.
 */
public class Triangle {
    private double side1;
    private double side2;
    private double side3;

    // Khởi tạo tam giác đều mặc định cạnh 1.0
    public Triangle() {
        this.side1 = 1.0;
        this.side2 = 1.0;
        this.side3 = 1.0;
    }

    // Khởi tạo tam giác với 3 cạnh cụ thể
    public Triangle(double side1, double side2, double side3) {
        if (isValidTriangle(side1, side2, side3)) {
            this.side1 = side1;
            this.side2 = side2;
            this.side3 = side3;
        } else {
            // Nếu không hợp lệ, tự đưa về mặc định
            this.side1 = 1.0;
            this.side2 = 1.0;
            this.side3 = 1.0;
        }
    }

    // --- Getter và Setter ---

    public double getSide1() { return side1; }
    public void setSide1(double side1) {
        if (side1 > 0) this.side1 = side1;
    }

    public double getSide2() { return side2; }
    public void setSide2(double side2) {
        if (side2 > 0) this.side2 = side2;
    }

    public double getSide3() { return side3; }
    public void setSide3(double side3) {
        if (side3 > 0) this.side3 = side3;
    }

    // Tính chu vi
    public double calculatePerimeter() {
        return side1 + side2 + side3;
    }

    // Tính diện tích theo công thức Heron
    public double calculateArea() {
        if (isValidTriangle(this.side1, this.side2, this.side3)) {
            double p = calculatePerimeter() / 2.0;
            return Math.sqrt(p * (p - side1) * (p - side2) * (p - side3));
        }
        return 0.0;
    }

    // Kiểm tra điều kiện tạo thành tam giác
    public boolean isValidTriangle(double a, double b, double c) {
        return a > 0 && b > 0 && c > 0 && (a + b > c) && (a + c > b) && (b + c > a);
    }

    // Phân loại tam giác (Đều, Cân, Vuông...)
    public String getTriangleType() {
        if (!isValidTriangle(side1, side2, side3)) return "Không phải tam giác";

        if (side1 == side2 && side2 == side3) return "Tam giác đều";

        boolean isIsosceles = (side1 == side2 || side2 == side3 || side1 == side3);
        
        // Kiểm tra tam giác vuông (dùng Pythagoras đảo)
        double a2 = side1 * side1;
        double b2 = side2 * side2;
        double c2 = side3 * side3;
        double epsilon = 1e-9; // Xử lý sai số số thực
        boolean isRight = Math.abs(a2 + b2 - c2) < epsilon || 
                          Math.abs(a2 + c2 - b2) < epsilon || 
                          Math.abs(b2 + c2 - a2) < epsilon;

        if (isRight && isIsosceles) return "Tam giác vuông cân";
        if (isRight) return "Tam giác vuông";
        if (isIsosceles) return "Tam giác cân";
        return "Tam giác thường";
    }
}
