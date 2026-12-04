import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
import java.util.List;

public class Day3
{
    public Day3(){}

    public static class Point //here we will be adding our 'trees'
    {
        int x;
        int y;

        public Point(int row, int col)
        {
            this.y = row;
            this.x = col;
        }
    }

    public static int Part1Check (char[][] map) //we dont use trees in this one. We just count the # directly.
    {
        int maxSizeX = map.length; //setting our bounds so we dont overflow
        int maxSizeY = map[0].length;

        int sqCount = 0;

        for (int row = 0; row < map.length; row++) {
            for (int col = 0; col < map[row].length; col++) {
                if (map[row][col] == '#') {
                    for (int size = 1; size < maxSizeX; size++) {
                        if (row + size < map.length && col + size < map[row].length) {
                            if (map[row][col + size] == '#' && map[row + size][col] == '#' && map[row + size][col + size] == '#')//if the size fits where the points should be
                                sqCount++; //add a square
                        }
                    }
                }
            }
        }
        return sqCount;
    }

    public static void Part2Check(char[][] map)
    {
        trees.clear(); //set array to 0
        Set<String> foundSquares = new HashSet<>(); //we will add squares to this as strings of coords, its a hash set so that we can eliminate duplicate squares
        //only one string of the same construction can exist in a hash set, its basically a list of individual items with no duplication allowed
        for (int row = 0; row < map.length; row++)
        {
            for (int col = 0; col < map[row].length; col++)
            {
                if(map[row][col] == '#')
                    trees.add(new Point(row,col)); //we are filling our trees list here.
            }
        }
        //now we need to iterate through the trees to check if they fit a definition of a square
        for(Point a : trees) //in our array of points for every x location
        {
            //for each point b in trees
            for(Point b : trees) //check all other points
            {
                if (a == b) //ignore the first place as we are starting there
                    continue;

                //calculate how far across and down to go in our current loop
                int dx = b.x - a.x; //we are essentially checking the distance from the first point
                int dy = b.y - a.y;
                int perpX = -dy; //and what is the perpendicular (for our 'sides')
                int perpY = dx;

                int cX = a.x + perpX; //now we are setting point C and D by using vector logic.
                int cY = a.y + perpY;
                int dX = b.x + perpX;
                int dY = b.y + perpY;

                //first perpendicular
                checkPoints(map, foundSquares, a, b, cX, cY, dX, dY);

                //second Perpendicular
                perpX = dy;
                perpY = -dx;

                cX = a.x + perpX;
                cY = a.y + perpY;
                dX = b.x + perpX;
                dY = b.y + perpY;

                checkPoints(map, foundSquares, a, b, cX, cY, dX, dY);
            }


        }
        int sCount = foundSquares.size();
        System.out.println("I found " + trees.size() + " trees in this map.");
        System.out.println("There are " + sCount + " squares and rotated squares");

    }

    /// this method is used to check all our points to see if they construct a square
    /// @param map
    /// @param foundSquares
    /// @param a
    /// @param b
    /// @param cX
    /// @param cY
    /// @param dX
    /// @param dY
    private static void checkPoints(char[][] map, Set<String> foundSquares, Point a, Point b, int cX, int cY, int dX, int dY) {
        if(cX >= 0 && cX < map[0].length && cY >= 0 && cY < map.length && dX >= 0 && dX < map[0].length && dY >= 0 && dY < map.length)
        {
            //this is now filtering anything bigger than our size. Now to figure out squares?
            if(map[cY][cX] == '#' && map[dY][dX] == '#')
            {
                List<String> corners = new ArrayList<>();

                corners.add(a.x + "," + a.y);
                corners.add(b.x + "," + b.y);
                corners.add(cX + "," + cY);
                corners.add(dX + "," + dY);

                Collections.sort(corners);

                String squareID = String.join("|", corners);
                foundSquares.add(squareID);
            }
        }
    }

    public static List<Point> trees = new ArrayList<>(); //we declare this before main.

    public static void main(String[] args)
    {
        List<String> rows = new ArrayList<>();

       try{
            Scanner scanner = new Scanner(new File("src\\AOC3.txt")); //scanner to read input file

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

        char[][] map = new char[rows.size()][rows.get(0).length()]; //adding the lines into the 2dimensional array so we can use it as a 'map'

        for(int row = 0; row<rows.size(); row++)
        {
            map[row] = rows.get(row).toCharArray();
        }

        int sqCount = Part1Check(map);

        System.out.println("There are " + sqCount + " non-rotated Squares in this map.");

        Part2Check(map);

    }
}
