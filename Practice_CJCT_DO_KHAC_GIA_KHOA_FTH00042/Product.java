/**
 * Lớp quản lý dữ liệu sản phẩm và kho hàng.
 */
public class Product {
    private int id;
    private String name;
    private String thumbnail;
    private double price;
    private int qty;
    private String description;

    // Hàm tạo sản phẩm trống
    public Product() {
        this.id = 0;
        this.name = "Chưa đặt tên";
        this.thumbnail = "no-image.png";
        this.price = 0.0;
        this.qty = 0;
        this.description = "Không có mô tả";
    }

    // --- Getter và Setter ---

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getThumbnail() { return thumbnail; }
    public void setThumbnail(String thumbnail) { this.thumbnail = thumbnail; }

    public double getPrice() { return price; }
    public void setPrice(double price) {
        if (price >= 0) this.price = price;
    }

    public int getQty() { return qty; }
    public void setQty(int qty) {
        if (qty >= 0) this.qty = qty;
    }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    // Hiển thị thông tin sản phẩm trong khung
    public void displayInfo() {
        ConsoleUtils.startBox("CHI TIẾT SẢN PHẨM");
        ConsoleUtils.printBoxRow("Mã sản phẩm", String.valueOf(id), ConsoleUtils.RESET);
        ConsoleUtils.printBoxRow("Tên sản phẩm", name, ConsoleUtils.CYAN);
        ConsoleUtils.printBoxRow("Ảnh minh họa", thumbnail, ConsoleUtils.RESET);
        ConsoleUtils.printBoxRow("Đơn giá", String.format("%,.0f VNĐ", price), ConsoleUtils.YELLOW);
        ConsoleUtils.printBoxRow("Tồn kho", String.valueOf(qty), ConsoleUtils.GREEN);
        ConsoleUtils.printBoxRow("Mô tả", description, ConsoleUtils.RESET);
        ConsoleUtils.endBox();
    }

    // Kiểm tra hàng trong kho có đủ không
    public boolean checkAvailability(int orderQty) {
        return orderQty > 0 && this.qty >= orderQty;
    }

    // Thực hiện đặt hàng và cập nhật tồn kho
    public double placeOrder(int orderQty) {
        if (checkAvailability(orderQty)) {
            this.qty -= orderQty; // Giảm kho
            return orderQty * this.price; // Trả về tổng tiền
        }
        return 0.0;
    }
}
