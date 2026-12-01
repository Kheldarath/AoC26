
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
        List<Integer> numbers = new ArrayList();

        try {
            Scanner scanner = new Scanner(new File("src\\AOC1.txt"));

            while(scanner.hasNextInt()) {
                numbers.add(scanner.nextInt());
            }

            scanner.close();
        } catch (FileNotFoundException var15) {
            System.out.println("File Not Found!");
            return;
        }

        Map<Integer, Integer> numberCount = new HashMap();

        for(int num : numbers) {
            numberCount.put(num, (Integer)numberCount.getOrDefault(num, 0) + 1);
        }

        int commonA = 0;
        int countA = 0;
        int commonB = 0;
        int countB = 0;
        int commonC = 0;
        int countC = 0;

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

        int answerA = commonA * commonB * commonC;
        System.out.println("Most common Numbers in order of appearence : " + commonA + " , " + commonB + " , " + commonC);
        System.out.println("They appear this amount of times : " + countA + " , " + countB + " , " + countC);
        System.out.println("Multiplied together they give : " + answerA);
        List<Map.Entry<Integer, Integer>> entries = new ArrayList(numberCount.entrySet());
        entries.sort(Comparator.comparing(Map.Entry::getValue));
        int lowestA = (Integer)((Map.Entry)entries.get(0)).getKey();
        int lowestB = (Integer)((Map.Entry)entries.get(1)).getKey();
        int lowestC = (Integer)((Map.Entry)entries.get(2)).getKey();
        int answerB = lowestA * lowestB * lowestC;
        System.out.println("The lowest occuring three numbers are : " + lowestA + " , " + lowestB + " , " + lowestC);
        System.out.println("When multiplied together this answer is " + answerB);
    }
}