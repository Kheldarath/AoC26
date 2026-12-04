import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Day2 {
    public Day2(){

    }

    public static void main(String[] args) {
        long start = System.nanoTime();
        String masterKey = "roygbv"; //our master index for where each waypoint appears in sequence.
        String program;

        try {
            Scanner scanner = new Scanner(new File("src\\AOC2.txt")); //opens a scanner to enter the inputs

            program = scanner.nextLine();

            scanner.close();

        } catch (FileNotFoundException var15) {
            System.out.println("File Not Found!");
            return;
        }

        //String program = "roygbvroygbvroygbv";

        int total = 0;
        char current ='r';

        //foreach concurrent character in the program
        for (char target : program.toCharArray())
        {
            int currentIndex = masterKey.indexOf(current); //where you are
            int targetIndex = masterKey.indexOf(target); //where you're going

            int difference = targetIndex - currentIndex; //how far it will be
            if(difference <= 0)
            {
                difference += 6; //to wrap around the loop
            }

            //System.out.println ("Current : " + current + " Target : " + target + " Difference : " + difference);

            total += difference;
            current = target;


        }

        //long finish1= System.nanoTime();
        //long duration1 = finish1 - start;
        //System.out.println("Duration of part : " + duration1/1_000_000.0);
        System.out.println("Answer A - Distance Travelled : " + total);

        //part 2
        long start2 = System.nanoTime();
        Map<Character, Integer> colourCount = new HashMap(); //this will be used for storing the colours and how many times they occur in the list

        //for each colour in program do:
        for(char col : program.toCharArray()) {
            colourCount.put(col, (Integer)colourCount.getOrDefault(col, 0) + 1); //add the character to the hash map and increment the value by 1. it does this by overwriting the key  value pair with an incremental increase
        }

        //used to compare based on how long each should take to get to from the last
        char[] order = {'r' , 'v', 'b' , 'g' , 'y' , 'o'};

        current = 'r'; //reset colour
        total = 0; //reset total

        for(char target : order)
        {
            int count = colourCount.getOrDefault(target, 0);

            for(int i = 0; i < count; i++)
            {
                int currentIndex = masterKey.indexOf(current); //where you are
                int targetIndex = masterKey.indexOf(target); //where you're going

                int difference = targetIndex - currentIndex; //how far it will be
                if(difference <= 0)
                {
                    difference += 6; //to wrap around the loop
                }

                total += difference;

                //System.out.println ("Current : " + current + " Target : " + target + " Difference : " + difference);

                current = target;
            }
        }

        System.out.println(colourCount);
        long finish2 = System.nanoTime();
        //long duration2 = finish2 - start2;
        long superDuration = finish2 - start;
        //System.out.println("Duration of part : " + duration2/1_000_000.0);
        System.out.println("SuperDuration : " + superDuration/1_000_000.0);
        System.out.println("Answer B - Distance Travelled : " + total);

    }

}
