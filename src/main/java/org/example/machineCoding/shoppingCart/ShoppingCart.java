package org.example.machineCoding.shoppingCart;

import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {

    Map<Integer, CartItem> map;

    public ShoppingCart(){
        this.map = new HashMap<>();
    }

    public void addProduct(int productId, String name, double price){
        if(!map.containsKey(productId)){
            CartItem item = new CartItem(productId, name, price);
            map.put(productId, item);
            return;
        }

        CartItem item = map.get(productId);

        if(item.getId() == productId){
            item.setQuantity(item.getQuantity() + 1);
        }


    }

    public void removeProduct(int productId){

        map.remove(productId);

    }

    public void updateQuantity(int productId, int quantity){

        CartItem item = map.get(productId);

        if(!map.containsKey(productId)){
            throw new IllegalArgumentException("Item not available in cart, please add first");
        }

        if(quantity == 0){
            map.remove(productId);
            return;
        }

        item.setQuantity(quantity);

    }

    public double calculateTotal(){

        double total = 0;
        for(CartItem item : map.values()){
            total = total + item.getPrice() * item.getQuantity();
        }
        return total;
    }

    public void displayCart(){
        map.forEach((key, value) -> {
            System.out.println(value.getName() + " - " + value.getPrice() + " - Quantity: " + value.getQuantity());
        });
    }
}
