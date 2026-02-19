package org.example;

public class Main {
    public static void main(String[] args) {
        Dish dumplings = new Dish("Dumplings",1100,450,30);
        Dish mashed = new Dish("Mashed potatoes with cutlet",800,400,25);
        Dish ribs = new Dish("Ribs",800,250,50);
        Courier ivan = new Courier("Ivan","8(913)356-66-09",4.76);
        Courier sergey = new Courier("Sergey","8(978)564-65-43",3.6);
        Customer denis = new Customer("Denis","Domodedovo 67","8(984)456-56-43");
        Customer tom = new Customer("Tom","Klimovsk 33","8(981)415-58-23");

        mashed.printInfo();
        dumplings.printInfo();
        ribs.printInfo();
        ivan.printInfo();
        sergey.printInfo();
        denis.printInfo();
        tom.printInfo();
    }
}