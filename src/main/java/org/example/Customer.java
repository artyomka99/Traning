package org.example;

public class Customer {
    private final String name;
    private final String address;
    private final String phone;

public Customer(String name,String address,String phone){
    this.name=name;
    this.address=address;
    this.phone=phone;
}

    public void printInfo(){
        System.out.println(name);
        System.out.println(address);
        System.out.println(phone);
    }
}
