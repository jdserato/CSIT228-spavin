package Feb07;


import java.util.InputMismatchException;
import java.util.Scanner;

public class Maim {

    public static void main(String[] args) { // catcher
        int[] arr = {1,2,3,4};
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter age: ");
        try {
            Animal jay = new Animal("Jay", sc.nextInt());
            System.out.println(jay);
            return;
        } catch (InputMismatchException e) {
            System.out.println("Invalid input.");
        } catch (NegativeAgeException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("THANK YOU");
        }
        System.out.println("after");
    }
}
