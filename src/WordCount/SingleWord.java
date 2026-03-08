package WordCount;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class SingleWord {
    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new FileReader("bigfile.txt"))) {
            // store onto list
            List<String> lines = new ArrayList<>();
            String s;
            while ((s = br.readLine()) != null) {
                lines.add(s);
            }
            int count = 0;
            long begin = System.currentTimeMillis();
            for (String line : lines) {
                count += line.trim().split("\\s+").length;
            }
            long end = System.currentTimeMillis();
            System.out.println("TIME = " + (end-begin));
            System.out.println("COUNT = " + count);
        } catch (IOException e) {
            System.out.println("Error reading file");
        }
    }
}
