package Entity;

public class DigitalProduct extends Product {
    private double size;

    public DigitalProduct(String id, String name, double price, double size) {
        super(id, name, price);
        this.size = size;
    }

    @Override
    public void displayInfo(){
        System.out.printf("| ID : %-5s | Name : %-20s | Price : %-10.2f | Size : %-10.2f MB |\n",
                getId(), getName(), getPrice(), size);
    }

    public double getSize() {
        return size;
    }

    public void setSize(double size) {
        if (size < 0) {
            throw new IllegalArgumentException("Dung lượng không hợp lệ!");
        }
        this.size = size;
    }
}