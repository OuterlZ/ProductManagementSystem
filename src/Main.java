
public class Main {

    public static void main(String[] args) {

        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Gaming Mouse");
        products[0].setCategory("Electronics");
        products[0].setPrice(12000);

        products[1] = new Product("Keyboard", "Electronics", 25000);

        products[2] = new Product();
        products[2].setName("Office Chair");
        products[2].setCategory("Furniture");
        products[2].setPrice(65000);

        products[3] = new Product("Headphones", "Accessories", 18000);

        products[4] = new Product("Desk", "Furniture", 90000);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        System.out.println();

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }
    }
}
