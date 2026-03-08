package Jan31;

public class Main {
    public static void main(String[] args) {
        Animal vince = new Bird("Vince");
        vince.speak();
        System.out.println(Math.sqrt(25));
        Cat ming = new Cat("Ming", 2);
        System.out.println(ming);
        Dog browny = new Dog("Browny");
        System.out.println(browny);
        Cat nyaw = new Cat("Nyaw", 3);
        Cat neko = new Cat("Neko");
        Cat minggay = new Cat("Minggay");
        Animal[] animals = {minggay, new Dog("Browny"), nyaw, neko, new Dog("Blacky"), ming};
        for (Animal a : animals) {
            a.speak(); // late-binding
        }
        Cat.printCount();
        System.out.println(neko.name.charAt(0));
        System.out.println(minggay.getAge());
        ming.scratch();
//        ming.age = -1000;
        ming.birthday();
        System.out.println(ming.getAge());
        ming.setLives(5);
        System.out.println(ming.getLives());
        ming.scratch(10);
    }
}
