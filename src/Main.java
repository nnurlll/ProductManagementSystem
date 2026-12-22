import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("TV");
        products[0].setCategory("Electronics");
        products[0].setPrice(300000);

        products[1] = new Product("Vacuum cleaner", "Electronics", 250000);

        products[2] = new Product();
        products[2].setName("Smartphone");
        products[2].setCategory("Electronics");
        products[2].setPrice(500000);

        products[3] = new Product("Jeans", "Clothes", 20000);

        products[4] = new Product("Coffee", "Food", 1400);


        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }
    }
}