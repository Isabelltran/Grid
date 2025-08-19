import java.io.File;  
import java.io.FileNotFoundException; 
import java.util.Scanner;

public class Grid {

    // Lager rutenettet 
    public int[][] MakeGrid(String txt){
        int[][] grid = new int[20][20]; 

        int row = 0; 
        try {
            File file = new File(txt);
            Scanner myReader = new Scanner(file);

            while (myReader.hasNextLine()) {
                String line = myReader.nextLine(); 
                String[] values = line.split(" "); 
                
                for (int col = 0; col < values.length; col++){
                    grid[row][col] = Integer.parseInt(values[col]);
                }
                
                row++;
            }
            myReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("Cannot find file");
            e.printStackTrace();
        }
        return grid;
    }

    // Finner det største produktet - Horisontalt 
    public int[] FindMaxH(int[][] grid){
        long max = 0;
        int[] numbers = new int[4]; 
        for (int row = 0; row < grid.length; row++){
            for (int col = 0; col <= grid[row].length - 4; col++){ 
                long prod = 1;
                int[] temp = new int[4]; 
                for (int k = 0; k < 4; k++){
                    prod *= grid[row][col + k];
                    temp[k] = grid[row][col + k];
                }
                if (max < prod){
                    max = prod; 
                    numbers = temp; 
                }
            }
        }

        return numbers; 
    }

    // Finner det største produktet - Vertikalt
    public int[] FindMaxV(int[][] grid){
    long max = 0;
    int[] numbers = new int[4]; 

    for (int col = 0; col < grid[0].length; col++){ 
        for (int row = 0; row <= grid.length - 4; row++){
            long prod = 1;
            int[] temp = new int[4];
            for (int k = 0; k < 4; k++){
                prod *= grid[row + k][col]; 
                temp[k] = grid[row + k][col];
            }
            if (max < prod){
                max = prod;
                numbers = temp;
            }
        }
    }
    return numbers; 
    }

    // Finner det største produktet - Diagonalt Høyre Prod 00, 11, 22, 33 
    public int[] FindMaxDR(int[][] grid){
        long max = 0;
        int[] numbers = new int[4]; 
        for (int row = 0; row <= grid.length - 4; row++){
            for (int col = 0; col <= grid[row].length - 4; col++){
                long prod = 1;
                int[] temp = new int[4];
                for (int k = 0; k < 4; k++){
                    prod *= grid[row + k][col + k];
                    temp[k] = grid[row + k][col + k];
                }
                if (max < prod){
                    max = prod;
                    numbers = temp;
                }
            }
        }
        return numbers; 
    }

    // Finner det største produktet - Diagonalt Venstre Prod 30 <- 21 <- 12 <- 03 
    public int[] FindMaxDL(int[][] grid){
        long max = 0;
        int[] numbers = new int[4];
        for (int row = 0; row <= grid.length - 4; row++){
            for (int col = 3; col < grid[row].length; col++){
                long prod = 1;
                int[] temp = new int[4];
                for (int k = 0; k < 4; k++){
                    prod *= grid[row + k][col - k];
                    temp[k] = grid[row + k][col - k];
                }
                if (max < prod){
                    max = prod;
                    numbers = temp;
                }
            }
        }
        return numbers; 
    }

    // Finner største til slutt 
    public int[] FindMaxInGrid(int[][] grid){
        int[] numbers = this.FindMaxH(grid);
        long max = multiply4(numbers);

        int[] temp_numbers = this.FindMaxV(grid);
        long temp_prod = multiply4(temp_numbers);
        if (max < temp_prod){
            max = temp_prod;
            numbers = temp_numbers;
        }

        temp_numbers = this.FindMaxDR(grid);
        temp_prod = multiply4(temp_numbers);
        if (max < temp_prod){
            max = temp_prod;
            numbers = temp_numbers;
        }

        temp_numbers = this.FindMaxDL(grid);
        temp_prod = multiply4(temp_numbers);
        if (max < temp_prod){
            max = temp_prod;
            numbers = temp_numbers;
        }
        return numbers; 
    }
    
    // Hjelpemetode for å gange array med 4 elementer. 
    private long multiply4(int[] numbers){
        long prod = 1;
        for (int n : numbers){
            prod *= n;
        }
        return prod;
    }

}

