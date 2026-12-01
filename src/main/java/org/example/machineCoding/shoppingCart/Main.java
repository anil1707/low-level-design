package org.example.machineCoding.shoppingCart;

public class Main {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();

        cart.addProduct(101, "Laptop", 50000);
        cart.addProduct(102, "Mouse", 500);
        cart.addProduct(101, "Laptop", 50000);

        cart.displayCart();

        System.out.println(cart.calculateTotal());

        cart.updateQuantity(102, 3);

        System.out.println(cart.calculateTotal());

        cart.removeProduct(101);

        System.out.println(cart.calculateTotal());
    }
}
