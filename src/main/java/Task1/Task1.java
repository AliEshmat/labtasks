package Task1;

import java.util.Arrays;
import java.util.Random;

    public class Task1 {
        public static void main(String[] args) {

            int[] array = new Random()
                    .ints(10, 1, 101)  // 10 numbers from 1 to 100
                    .toArray();

            Arrays.stream(array)
                    .forEach(e -> System.out.print(e + " "));

            int min = Arrays.stream(array).min().getAsInt();
            int max = Arrays.stream(array).max().getAsInt();

            System.out.println("\nMinimum value: " + min);
            System.out.println("Maximum value: " + max);
        }
    }

