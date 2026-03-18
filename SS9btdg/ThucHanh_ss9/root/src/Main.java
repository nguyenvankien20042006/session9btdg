import Entity.Product;
import database.ProductDatabase;
import factory.ProductFactory;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductDatabase db = ProductDatabase.getInstance();

        while (true) {
            System.out.println("\n📝 ---------------------- QUẢN LÝ SẢN PHẨM ----------------------");
            System.out.println("1. Thêm mới sản phẩm");
            System.out.println("2. Xem danh sách sản phẩm");
            System.out.println("3. Cập nhật thông tin sản phẩm");
            System.out.println("4. Xoá sản phẩm");
            System.out.println("5. Thoát");
            System.out.println("-----------------------------------------------------------------------");
            System.out.print("Lựa chọn của bạn: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.println("Chọn loại sản phẩm (1: Physical, 2: Digital): ");
                    int type = Integer.parseInt(sc.nextLine());
                    Product p = ProductFactory.createProduct(type, sc);
                    if (p != null) {
                        db.addProduct(p);
                        System.out.println("Thêm thành công!");
                    }
                    break;

                case 2:
                    List<Product> list = db.getAllProducts();
                    if (list.isEmpty()) {
                        System.out.println("Danh sách trống!");
                    } else {
                        for (Product prod : list) {
                            prod.displayInfo();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Nhập ID cần cập nhật: ");
                    String idUpdate = sc.nextLine();
                    System.out.print("Tên mới: ");
                    String newName = sc.nextLine();
                    System.out.print("Giá mới: ");
                    double newPrice = Double.parseDouble(sc.nextLine());
                    db.updateProduct(idUpdate, newName, newPrice);
                    break;

                case 4:
                    System.out.print("Nhập ID cần xoá: ");
                    String idDelete = sc.nextLine();
                    db.deleteProduct(idDelete);
                    System.out.println("Đã xoá!");
                    break;

                case 5:
                    System.out.println("Thoát chương trình...");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}