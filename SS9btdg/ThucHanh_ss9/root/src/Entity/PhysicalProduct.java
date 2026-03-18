package Entity;

public class PhysicalProduct extends Product {
    private double weight;

    public PhysicalProduct(String id, String name, double price, double weight) {
        super(id, name, price);
        this.weight = weight;
    }

    @Override
    public void displayInfo(){
        System.out.printf("| ID : %-5s | Name : %-20s | Price : %-10.2f | Weight : %-10.2f |\n",
                getId(), getName(), getPrice(), weight);
    }
}