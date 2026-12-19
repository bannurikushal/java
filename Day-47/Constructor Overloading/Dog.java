package Opps;

public class Dog {
    String name;
    int price;
    String breed;
    Dog(){
        System.out.println("inside the default");
    }
//    Dog(String n,int a,String b){
//        name =n;
//        price =a;
//        breed =b;
//    }
    Dog(String name){
        System.out.println("two");

    }
    Dog(String breed,int price,String name){
        System.out.println("Three");
    }


}
