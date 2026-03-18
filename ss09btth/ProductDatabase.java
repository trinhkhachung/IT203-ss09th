package ss09btth;

import java.util.ArrayList;
import java.util.List;

public class ProductDatabase {
    private static ProductDatabase instance;
    private List<Product> products;

    private ProductDatabase() {
        products = new ArrayList<>();
    }

    public static ProductDatabase getInstance() {
        if (instance == null) {
            instance = new ProductDatabase();
        }
        return instance;
    }

    public void addProduct(Product p) {
        products.add(p);
    }

    public void showAll() {
        if (products.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }
        for (Product p : products) {
            p.displayInfo();
        }
    }

    public void deleteProduct(String id) {
        products.removeIf(p -> p.getId().equals(id));
    }

    public void updateProduct(String id, Product newProduct) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(id)) {
                products.set(i, newProduct);
                return;
            }
        }
        System.out.println("Không tìm thấy sản phẩm!");
    }
}