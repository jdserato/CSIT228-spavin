package Jan31;

public abstract class Animal extends Object {
    String name;
    private int age;
    static int count;

    public Animal(String n) {
        this(n, 2);
    }
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
        count++;
    }

    public abstract void speak();

    public int getAge() {
        return age;
    }
    static void printCount() {
        System.out.println("Total number of cats: " + count);
    }

    public void birthday() {
        age++;
        System.out.println("Happy birthday, " + name +". You are now " + age + " yrs old");
    }
    @Override
    public String toString() {
        return getClass().getSimpleName() + " " + name + " (" + getAge() + ")";
    }
}
