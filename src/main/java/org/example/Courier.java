package org.example;

public class Courier {
    private final String name;
    private final String phone;
    private final double rating;

    public Courier(String name,String phone,double rating){
        this.name=name;
        this.phone=phone;
        this.rating=rating;
    }

    public void printInfo(){
        System.out.println(name);
        System.out.println(phone);
        System.out.println(rating);
    }
}
