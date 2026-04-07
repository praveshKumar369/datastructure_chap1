
import java.util.Scanner;
public class AverageOfArrayElements {
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int n = sc.nextInt();
       int [] array = new int[n];
       System.out.println("Enter the numbers");
       for(int i=0; i<n; i++){
           array[i] = sc.nextInt();
       }
       int Avg = AverageArray(array);
       System.out.println(Avg);
    }
    public static int AverageArray(int[]array){
        int sum = 0;
        for(int i=0; i<array.length; i++){
            sum = sum + array[i];
        }
        return sum/ array.length;
    }

}