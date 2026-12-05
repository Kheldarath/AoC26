import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Day4 {

    public Day4(){}

    // we need to check the length of the string,
    //we need to check a letter within the string.
    //we need to check if the string has other letters
    //we need to try and find the minimum length in which those letters can repeat without overwriting.

    /// used to check whether a pattern makes sense with the available data
    /// @param barcode
    /// @param paLength
    /// @return
    public static boolean patternWorks(String barcode , int paLength)
    {
        Map<Integer, Character> slotColours = new HashMap<>();

        for (int i = 0; i < barcode.length(); i++)
        {
            char colour = barcode.charAt(i);

            if(colour == '?')
                continue;

            int slot = i % paLength;

            if(!slotColours.containsKey(slot))
            {
                slotColours.put(slot , colour);
            }
            else if(slotColours.get(slot) != colour)
            {
                return false;
            }
        }

        return true;
    }


    public static void main(String[] args)
    {
        /*String[] barcodes =
                {
                "rgbrgbrgbr",
                "?rv",
                "o??v???y",
                "??bg?v??",
                "??b?????",
                "???"
        };*/

        List<String> rows = new ArrayList<>();

        try{
            Scanner scanner = new Scanner(new File("src\\AOC4.txt")); //scanner to read input file

            while(scanner.hasNextLine())
            {
                rows.add(scanner.nextLine());
            }
            scanner.close();

        }
        catch(FileNotFoundException e) {
            System.out.println("File not found!");
            return;
        }

        List<String> barcodes = new ArrayList<>();
        for(String row:rows)
        {
            barcodes.add(row);
        }

        StringBuilder uberCode = new StringBuilder();

        for(String barcode : barcodes)
        {
            uberCode.append(barcode);
        }

        String ultiCode = uberCode.toString();

        int totala =0;
        long start = System.nanoTime();
        for(String barcode : barcodes)
        {
            for(int length = 1; length <= barcode.length(); length++) //for the length of the barcode input check the minimum
            {
                if(patternWorks(barcode , length))//this will trigger as soon as the length makes sense. (No conflicts)
                {
                    //System.out.println("Pattern works with length " + length);
                    totala += length;
                    break;
                }
            }
        }

        int totalb=0;

        for(int length = 1; length <= ultiCode.length(); length++) //for the length of the barcode input check the minimum
        {
            if(patternWorks(ultiCode , length))//this will trigger as soon as the length makes sense. (No conflicts)
            {
                System.out.println("Pattern works with length " + length);
                totalb += length;
                break;
            }
        }

        long finish = System.nanoTime();
        double took = (finish - start) / 1_000_000;
        System.out.println("Total instructions needed = " + totala + "\nTOtal instructions needed for concacted string = " + totalb);
        System.out.println("Took " + took + "ms to compute");
    }
}
