import java.util.Scanner;
public class Array_Reverse_System{
    public static Scanner input = new Scanner(System.in);
    public static void reverse (int [] array){
        System.out.println("Printing the reverse of given array.");
        for (int i = array.length-1 ; i>=0;i--){
            System.out.println(array[i]);
        }
    }
    public static void main(String[] args) {
        int [] array = new int[10];
        System.out.println("Enter an array you want to reverse.");
        for (int i = 0 ; i < array.length;i++){
            array[i]= input.nextInt();
        }
        reverse(array);
    }
}
