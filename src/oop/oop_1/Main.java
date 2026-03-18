package oop.oop_1;

public class Main {
    public static void main(String[] args){
        Product product1 = new Product();
        System.out.println(product1);
        System.out.println(product1.getID());

        product1.id = "id";
        product1.setTitle("title");
        product1.price = "price";

        Product product2 = new Product();
        System.out.println(product1);
        System.out.println(product1.id);


    }
}