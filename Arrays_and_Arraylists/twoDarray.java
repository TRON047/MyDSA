package Arrays_and_Arraylists;


public class twoDarray
{
    public static void main(String[] args)
    {
        // 1. Declare, create, and initialize a 2D array in a single line
        int[][] numbers = {
                {10, 20, 30},
                {40, 50, 60}
        };

        // 2. Access and print array elements using nested for-each loop
        System.out.println("Numbers are:");
        for (int[] row : numbers)
        {
            for (int num : row)
            {
                System.out.print(num + " ");
            }
            System.out.println(); // Move to next row
        }
    }
}