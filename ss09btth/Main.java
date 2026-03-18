package ss09btth;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductDatabase db = ProductDatabase.getInstance();

        while (true) {
            System.out.println("\n--- QUẢN LÝ SẢN PHẨM ---");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Xem danh sách");
            System.out.println("3. Cập nhật");
            System.out.println("4. Xóa");
            System.out.println("5. Thoát");

            System.out.print("Chọn: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.println("1. Physical | 2. Digital");
                    int type = Integer.parseInt(sc.nextLine());
                    Product p = ProductFactory.createProduct(type, sc);
                    db.addProduct(p);
                    break;

                case 2:
                    db.showAll();
                    break;
                case 3:
                    System.out.print("Nhập ID cần sửa: ");
                    String idUpdate = sc.nextLine();
                    System.out.println("1. Physical | 2. Digital");
                    int newType = Integer.parseInt(sc.nextLine());
                    Product newP = ProductFactory.createProduct(newType, sc);
                    db.updateProduct(idUpdate, newP);
                    break;
                case 4:
                    System.out.print("Nhập ID cần xóa: ");
                    String idDelete = sc.nextLine();
                    db.deleteProduct(idDelete);
                    break;
                case 5:
                    System.exit(0);
            }
        }
    }
}
