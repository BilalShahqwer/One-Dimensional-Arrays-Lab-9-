import java.util.*;
public class Finding_Sum_Of_Array {
    public static Scanner input = new Scanner (System.in);
    public static void main (String args []){
        int [] array = new int [5];
        System.out.println("Enter array of element!");
        for (int i = 0 ; i < array.length ; i++ ){
            array [i] = input.nextInt();

        }
        System.out.println("Sum of the given array is ..."+ sum(array));
    }
static int sum ( int [] arr){
    int s = 0;
    for (int x: arr)
        s+=x;
        return s;
}
}
