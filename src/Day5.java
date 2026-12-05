import java.util.*;

public class Day5
{
    public Day5()
    {

    }

    static String[] buttons =
            {
                    "*5",
                    "oct",
                    "7",
                    "0->9",
                    "bksp",
                    "8",
                    "1->9",
                    "/3",
                    "*6"
            };


    //static String[] buttons = {"9", "*9","/2" ,"1->9","oct","bksp"};

    public static long ReplaceNumeral(long value, char rValue, char nValue)
    {
        String figures = Long.toString(value);

        figures = figures.replace(rValue, nValue);

        return Long.parseLong(figures);
    }

    public static long ApplyButton(long value, String button)
    {

        switch(button) {
            case ("*5"):
            {
                return value*5;

            }
            case("oct"):
            {
                String octString = Long.toOctalString(value);

                return Long.parseLong(octString);

            }
            case("7"):
            {
                if(value == 0)
                {
                    return 7;
                }
                return Long.parseLong(value + "7");
            }
            case("9"):
            {
                if(value == 0)
                {
                    return 9;
                }
                return Long.parseLong(value + "9");
            }
            case("0->9"):
            {
                return ReplaceNumeral(value , '0', '9');

            }
            case("bksp"):
            {
                return value/10;
            }
            case("8"):
            {
                if(value == 0)
                {
                return 8;
                }
                return Long.parseLong(value + "8");
            }
            case("1->9"):
            {
                return ReplaceNumeral(value, '1', '9');
            }
            case("/3"):
            {
                return(value / 3);
            }
            case("/2"):
            {
                return(value /2);
            }
            case("*6"):
            {
                return value*6;
            }
            case("*9"):
            {
                return value*9;
            }
            default:
            {
                return value;
            }
        }

    }

    public static void main(String[] args)
    {
        Set<Long> currentStates = new HashSet<>();
        currentStates.add(0L);

        Set<Long> allStates=new HashSet<>();
        allStates.add(0L);

        long total = 0;

        for(int i = 0; i < 3; i++)
        {
            Set<Long> nextStates = new HashSet<>();
            for(long value : currentStates)
            {
                for (String button : buttons)
                {

                    long result = ApplyButton(value, button);



                    //System.out.println(button + " : " + result);
                    nextStates.add(result);
                    allStates.add(result);

                }

            }
            System.out.println(nextStates);
            currentStates = nextStates;
        }

       for(long item : allStates)
       {
           total += item;
       }

        System.out.println(total);

       //part 2
        currentStates.clear();
        currentStates.add(0L);
        allStates.clear();
        allStates.add(0L);
        total = 0;

        while(!currentStates.isEmpty())
        {
            Set<Long> nextStates = new HashSet<>();
            for(long value : currentStates)
            {
                for (String button : buttons)
                {
                    long result = ApplyButton(value, button);

                    if(result > 9999)
                    {
                        result = value;
                    }
                    //System.out.println(button + " : " + result);
                    if(!allStates.contains(result))
                    {
                        allStates.add(result);
                        nextStates.add(result);
                    }
                }
            }
            System.out.println(nextStates);
            currentStates = nextStates;
        }

        for(long item : allStates)
        {
            total += item;
        }
        System.out.println("Total is : " + total);
    }
}
