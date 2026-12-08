 class Dog{
    float height;
    float weight;
    int age;

    public String OwnerName (String OwnerKaNaam){
        return OwnerKaNaam +" Ka" +" Kutta";
    }
}



public class ClassAndObj{
public static void main(String[] args) {
    System.out.println("Hello");

    Dog Labrador= new Dog();
    Dog GermanShepard = new Dog();

    Labrador.age=5;
    Labrador.weight=97.5f;
    Labrador.height=114.3f;

    
    GermanShepard.age=5;
    GermanShepard.weight=97.5f;
    GermanShepard.height=114.3f;


    System.out.println(Labrador.age);
    System.out.println(Labrador.OwnerName("Shyam Lal"));
    




}

}