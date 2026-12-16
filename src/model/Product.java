package model;

public class Product {

    private int ID;
    private String name;
    private double price;
    private int quantity;
    private String brand;

    public Product(int ID, String name, double price, int quantity, String brand)
    {
        this.ID = ID;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.brand = brand;
    }


    public double getTotalPrice(){
        return price * quantity;
    }

    public int getID(){
        return this.ID;
    }

    public String getName(){
        return this.name;
    }
    public double getPrice(){
        return this.price;
    }
    public int getQuantity(){
        return this.quantity;
    }
    public String getBrand(){
        return this.brand;
    }

    public void setID(int ID){
        this.ID = ID;
    }

    public void setName(String name){
         this.name = name;
    }

    public void setPrice(double price){
        this.price = price;
    }
    public void setQuantity(int quantity){
        this.quantity = quantity;
    }

    public void setBrand(String brand){
        this.brand = brand;
    }
 
    
    public String toString(){
        return "The product: " + name + "The price: " + price + "The quantity " + quantity + "The brand " + brand;
    }
}
