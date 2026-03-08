package Feb07;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class Main {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("meow.txt"));
        } catch (FileNotFoundException e) {
            System.out.println("No file");
        }
    }
}
