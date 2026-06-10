package model;

import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private List<Product> productList = new ArrayList<>();

    public List<Product> getProductList() {
        return productList;
    }

    public void setProductList(List<Product> productList) {
        this.productList = productList;
    }

    public boolean checkAvailability(int id, int quantity)
    {
        return false;
    }

    public void addProduct(int id, String name, int quantity, double price)
    {
        Product product = new Product(id,name,quantity,price);
        productList.add(product);
    }

    public void updateProduct(int id,int quantity)
    {
        Product product = productList.stream()
                .filter(a->a.getId() == id)
                .findFirst().orElse(null) ;
        if(product != null)
            product.setQuantity(product.getQuantity()+quantity);
    }
    public void createProduct()
    {
        addProduct(1,"Apple",50,50);
        addProduct(1,"Banana",20,10);
        addProduct(1,"Lichie",10,30);
        addProduct(1,"Cashew",60,30);
    }
}
