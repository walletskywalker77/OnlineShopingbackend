package oop.oop_1;

public class Product {
    String id;
    private String title;
    String price;


    public void product(String ID){
        this.id = ID;
    }

    public void product(String ID, String title) {
        this.id = ID;
        this.title = title;
    }

    public String getID(){
        return this.id;
    }
    public void setID(String ID){
        this.id = ID;
    }

    public String getTitle(){
        return this.title;
    }
    public void setTitle(String title){
        this.title = title;
    }
}


