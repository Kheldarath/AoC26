using System;
using System.Collections.Generic;

namespace Advent_of_CSharp
{
    public class Day4
    {
        public Day4()
        {
        }

        public static bool PatternWorks(string pattern, int paLength)
        {
            Dictionary<int, char> slotColours = new Dictionary<int, char>();

            for (int i = 0; i < pattern.Length; i++)
            {
                char colour = pattern[i];
                if (colour == '?')
                    continue;

                int slot = i % paLength;

                if (!slotColours.ContainsKey(slot))
                {
                    slotColours.Add(slot, colour);
                }
                else if (slotColours[slot] != colour)
                {
                    return false;
                }

            }
            return true;
        }

        public static void Main(string[] args)
        {
            int total = 0;

            //    string[] barcodes =
            //    {
            //    "rgbrgbrgbr",
            //    "?rv",
            //    "o??v???y",
            //    "??bg?v??",
            //    "??b?????",
            //    "???"
            //};

            string[] barcodes = System.IO.File.ReadAllLines("AOC4.txt");

            foreach (string barcode in barcodes)
            {
                for (int length = 1; length <= barcode.Length; length++)
                {
                    if (PatternWorks(barcode, length))
                    {
                        //Console.WriteLine($"Barcode: {barcode}, Length: {length} works!");
                        total += length;
                        break;
                    }
                }
            }

            string uberCode = "";

            int uberTot=0;

            foreach (string barcode in barcodes)
            {
                uberCode += barcode;
            }

            for(int length = 1; length <= uberCode.Length; length++)
            {
                if (PatternWorks(uberCode, length))
                {
                    //Console.WriteLine($"UberCode: {uberCode}, Length: {length} works!");
                    uberTot += length;
                    break;
                }
            }

            Console.WriteLine($"Total: {total}");
            Console.WriteLine($"Uber Total: {uberTot}");

        }



    } 
}