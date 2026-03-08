package Jan31;

public class Dog extends Animal{
    public Dog(String n) {
        super(n);
    }

    public void speak() {
        System.out.println(name + ": Woof" );
    }
}
