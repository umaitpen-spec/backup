package model;

public class Seller extends User{
    private Inventory inventory;

    public Seller(int id, String name, String userName, String password, String phoneNumber, String email,UserType userType) {
        super(id, name, userName, password, phoneNumber, email,userType);
    }

}
