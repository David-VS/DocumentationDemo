package be.ehb.demo;

public class Main {
    static void main(String[] args) {

        WinkelMandje mandje = new WinkelMandje();

        Product p = new Product(25.99, "Logitech mouse", "a mouse");
        mandje.addProduct(p, 2);
    }
}
