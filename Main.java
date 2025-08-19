import java.util.*;

public class Main {
    public static void main(String[] args) {

      // Test grid2.txt
      Grid grid = new Grid();
      int[][] g = grid.MakeGrid("grid2.txt");
      int[] prod = grid.FindMaxInGrid(g);

      long max = 1;
      for(int p : prod){
        System.out.println(p);
        max *= p;
      }
      System.out.println("Største produktet er: " + max); 

      Grid testGrid = new Grid();
      int[][] testG = grid.MakeGrid("grid1.txt");
      
      // Tester for grid1.txt
      int[] prodH = testGrid.FindMaxH(testG);
      int[] prodV = testGrid.FindMaxV(testG);
      int[] prodDR = testGrid.FindMaxDR(testG);
      int[] prodDL = testGrid.FindMaxDL(testG);

      int[] testMax = testGrid.FindMaxInGrid(testG);

      int sum = 1; 

      for (int n : testMax){
        sum *= n;
      }

      assert Arrays.equals(prodH,  new int[]{1, 2, 3, 4}) : "Forventet [1, 2, 3, 4], men fikk " + Arrays.toString(prodH); // java -ea test.java
      assert Arrays.equals(prodV,  new int[]{2, 2, 2, 4}) : "Forventet [2, 2, 2, 4], men fikk " + Arrays.toString(prodV); // java -ea test.java
      assert Arrays.equals(prodDR,  new int[]{1, 2, 5, 1}) : "Forventet [1, 2, 5, 1], men fikk " + Arrays.toString(prodDR); // java -ea test.java
      assert Arrays.equals(prodDL,  new int[]{6, 5, 4, 7}) : "Forventet [6, 5, 4, 7], men fikk " + Arrays.toString(prodDL); // java -ea test.java
      assert Arrays.equals(testMax,  new int[]{6, 5, 4, 7}) : "Forventet [6, 5, 4, 7], men fikk " + Arrays.toString(testMax); // java -ea test.java
      assert sum == 840 : "Forventet 840, men fikk: " + sum;

  }
}