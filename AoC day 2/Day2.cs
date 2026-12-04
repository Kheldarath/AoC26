using System;
using System.Diagnostics;

public class Day2
{
	public Day2()
    {
    }

    public static void Main(string[] args)
    {
        Stopwatch timer = new Stopwatch();
        timer.Start();

        string masterKey = "roygbv"; //master index for where each letter is in sequence.
        string program = System.IO.File.ReadAllText("AOC2.txt");

        //string program = "roygbvroygbvroygbv";  //test string to check if the program is working correctly.

        int total = 0;
        char current = 'r';

        foreach (char target in program)
        {
            int currentIndex = masterKey.IndexOf(current);
            int targetIndex = masterKey.IndexOf(target);

            int distance = (targetIndex - currentIndex);
            if (distance <= 0)
            {
                distance += 6;
            }

            Console.WriteLine($"Current: {current} Target: {target} Distance: {distance}");

            total += distance;
            current = target;
        }

        Console.WriteLine($"Total A: {total}");

        //part 2
        Dictionary<char, int> colourCount = new Dictionary<char, int>();

        foreach (char col in program)
        {
            if (!colourCount.ContainsKey(col))
            {
                colourCount.Add(col, 1);
            }
            else
            {
                colourCount[col]++;
                /*
                 * Arrays answer "What's in position 5?"
                 * Dictionaries answer "What's associated with key 5?"
                 * This is why it works. as [Number] refers to the key that has the same value as the number in the list. The value of that key is then incremented by 1.
                 */
            }
        }
        char[] order = { 'r', 'v', 'b', 'g', 'y', 'o' };

        current = 'r';
        total = 0;

        foreach (char target in order)
        {
            int count = colourCount.GetValueOrDefault(target, 0);

            for (int i = 0; i < count; i++)
            {
                int currentIndex = masterKey.IndexOf(current);
                int targetIndex = masterKey.IndexOf(target);
                int distance = (targetIndex - currentIndex);
                if (distance <= 0)
                {
                    distance += 6;
                }
                Console.WriteLine($"Current: {current} Target: {target} Distance: {distance}");
                total += distance;
                current = target;
            }
        }

        Console.WriteLine(colourCount);
        Console.WriteLine($"Total B: {total}");

        timer.Stop();
        Console.WriteLine($"Execution time: {timer.ElapsedMilliseconds} ms");
    }
}
