// lets try AOC day 1 in c#
using System;
using System.Collections.Generic;
using System.Linq;
using System.Diagnostics;

public class Day1
{
    public static void Main(string[] args)
    {
        Stopwatch timer = new Stopwatch();
        timer.Start();
        List<int> numbers = new List<int>();

        string[] lines = System.IO.File.ReadAllLines("AOC1.txt");
        
        foreach (string line in lines)
        {
            if (int.TryParse(line, out int number))
            {
                numbers.Add(number);
            }
        }

        Dictionary<int, int> numberCounts = new Dictionary<int, int>();
        foreach (int number in numbers)
        {
            if(!numberCounts.ContainsKey(number))
            {
                numberCounts.Add(number, 1);
            }
            else
            {
                numberCounts[number]++;

                /*
                 * Arrays answer "What's in position 5?"
                 * Dictionaries answer "What's associated with key 5?"
                 * This is why it works. as [Number] refers to the key that has the same value as the number in the list. The value of that key is then incremented by 1.
                 */
            }
        }

        int commonA = 0;
        int commonB = 0;
        int commonC = 0;
        int countA = 0;
        int countB = 0; 
        int countC = 0;

        foreach(var number in numberCounts)
        {
            if(number.Value > countC)
            {
                if(number.Value > countB)
                {
                    if (number.Value > countA)
                    {
                        countA = number.Value;
                        commonA = number.Key;
                    }
                    else
                    {
                        countB = number.Value;
                        commonB = number.Key;
                    }
                }
                else
                {
                    countC = number.Value;
                    commonC = number.Key;
                }
            }
        }

        int answerA = commonA*commonB*commonC;
        Console.WriteLine($"The three most common occuring IDS are {commonA}, {commonB}, and {commonC}. \nWith them appearing {countA}, {countB}, and {countC} times respectively. \nMultiplied together they make {answerA}");

        //part 2
        var sortedPairs = numberCounts.OrderBy(x => x.Value).ToList();

        int lowestA = sortedPairs[0].Key;
        int lowestB = sortedPairs[1].Key;
        int lowestC = sortedPairs[2].Key;

        int answerB = lowestA * lowestB * lowestC;

        Console.WriteLine($"The Lowest three occuring numbers are {lowestA}, {lowestB}, and {lowestC}. \nMultiplied together they make {answerB}");
        
        timer.Stop();
        Console.WriteLine($"Execution time: {timer.ElapsedMilliseconds} ms");   
    }
}
