package service;

import model.Cart;
import model.Inventory;
import model.Product;
import model.User;

import java.util.ArrayList;
import java.util.List;

public class OrderService {
    List<Cart> cartList = new ArrayList<>();
    Inventory inventory = new Inventory();

    List<Product> invProduct =  inventory.getProductList();
    Cart cart;
    public OrderService(int cartId, User user)
    {
        cart = new Cart(cartId,user,new ArrayList<Product>());
    }

    public void addCart(int cartId,int productId,int quantity)
    {
        Product product = invProduct.stream()
                .filter(a->a.getId() == productId)
                .findFirst().orElse(null);
        if(product != null) {
            if (product.getQuantity() < quantity)
                System.out.println("Not Enough Stock Available!");
           else
            {
                List<Product> cartList = cart.getProductList();
                product.setQuantity(quantity);
                cartList.add(product);
                System.out.println("Item Added to the Cart!");
            }

        }
    }
    public void deleteCart(int cartId,int productId)
    {
        Product product = invProduct.stream()
                .filter(a->a.getId() == productId)
                .findFirst().orElse(null);

    }
    public void updateCart(int cartId,int productId,int quantity)
    {
        Product product = invProduct.stream()
                .filter(a->a.getId() == productId)
                .findFirst().orElse(null);
        if(product != null) {
            if (product.getQuantity() < quantity)
                System.out.println("Not Enough Stock Available!");
            else {
                List<Product> cartList = cart.getProductList();
                product.setQuantity(product.getQuantity() + quantity);
                cartList.add(product);
                System.out.println("Item Updated to the Cart!");
            }
        }
    }
}
