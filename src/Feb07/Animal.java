package Feb07;

public class Animal {
    private String name;
    private int age;

    public Animal(String name, int age) throws NegativeAgeException {
        this.name = name;
        setAge(age);
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) throws NegativeAgeException{ // propagator
        if (age < 0) {
            throw new NegativeAgeException(age);
        }
        this.age = age;
    }

    @Override
    public String toString() {
        return name + " (" + age + ")";
    }
}
