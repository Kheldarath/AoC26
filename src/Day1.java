
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Day1 {
    public Day1() {
    }

    public static void main(String[] args) {
        long start = System.nanoTime();
        List<Integer> numbers = new ArrayList(); //this sets up the list for all the inputs

        try {
            Scanner scanner = new Scanner(new File("src\\AOC1.txt")); //opens a scannere to enter the inputs

            while(scanner.hasNextInt()) {
                numbers.add(scanner.nextInt());
            }

            scanner.close();
        } catch (FileNotFoundException var15) {
            System.out.println("File Not Found!");
            return;
        }

        Map<Integer, Integer> numberCount = new HashMap(); //this will be used for storing the numbers and how many times they occur in the list

        //for each num in numbers do:
        for(int num : numbers) {
            numberCount.put(num, (Integer)numberCount.getOrDefault(num, 0) + 1); //add the number to the hash map and increment the value by 1. it does this by overwriting the key  value pair with an incremental increase
        }

        int commonA = 0;
        int countA = 0;
        int commonB = 0;
        int countB = 0;
        int commonC = 0;
        int countC = 0;

        //we need to iterate over the loop to sort the most regularly occuring numbers
        for(Map.Entry<Integer, Integer> entry : numberCount.entrySet()) {
            if ((Integer)entry.getValue() > countC) {
                if ((Integer)entry.getValue() > countB) {
                    if ((Integer)entry.getValue() > countA) {
                        countA = (Integer)entry.getValue();
                        commonA = (Integer)entry.getKey();
                    } else {
                        countB = (Integer)entry.getValue();
                        commonB = (Integer)entry.getKey();
                    }
                } else {
                    countC = (Integer)entry.getValue();
                    commonC = (Integer)entry.getKey();
                }
            }
        }

        int answerA = commonA * commonB * commonC; //for our puzzle solution
        System.out.println("Most common Numbers in order of appearence : " + commonA + " , " + commonB + " , " + commonC);
        System.out.println("They appear this amount of times : " + countA + " , " + countB + " , " + countC);
        System.out.println("Multiplied together they give : " + answerA);

        //below we are setting up for part 2
        List<Map.Entry<Integer, Integer>> entries = new ArrayList(numberCount.entrySet()); //this creates a list of pointers/references to the keyValue pairs in our original list

        entries.sort(Comparator.comparing(Map.Entry::getValue)); //sorts the list by value size
        int lowestA = (Integer)((Map.Entry)entries.get(0)).getKey();
        int lowestB = (Integer)((Map.Entry)entries.get(1)).getKey();
        int lowestC = (Integer)((Map.Entry)entries.get(2)).getKey();
        int answerB = lowestA * lowestB * lowestC;
        //we now have the three least occurring numbers
        System.out.println("The lowest occurring three numbers are : " + lowestA + " , " + lowestB + " , " + lowestC);
        System.out.println("When multiplied together this answer is " + answerB);
        // here the answer for part 2 is printed.

        //below we simply measure how long it took
        long finish = System.nanoTime();
        long duration = finish - start;
        double took = duration/1_000_000.0;
        System.out.println("took " + took + " ms");
    }
}