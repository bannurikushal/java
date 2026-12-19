package Opps;

public class DogInfo {
    public static void main(String[] args){
        Dog d1=new Dog();
        d1.name="germany";
        d1.price=1234;
        d1.breed="Nothing";
        System.out.println(d1.name);
        System.out.println(d1.price);
        System.out.println(d1.breed);
//        Dog d2=new Dog("Luccy",67000,"Local");
//        System.out.println(d2.name);
//        System.out.println(d2.price);
//        System.out.println(d2.breed);
        Dog d2=new Dog("nothing");
        Dog d3=new Dog("Local",1200,"Ramu");



    }
}
