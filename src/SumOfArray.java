import java.util.Scanner;

public class SumOfArray{

    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Array Size");
        int size = sc.nextInt();
         int[] array = new int[size];
         System.out.println("Enter the numbers");
        for(int i=0 ; i<size ; i++){
array[i] = sc.nextInt();
        }
        int sum = calculateSum(array);

System.out.println(sum);
    }
    public static int calculateSum(int[] array) {
            int sum =0 ;
        for(int i=0; i < array.length; i++){
            sum = sum + array[i];
        }
return sum;
    }
}