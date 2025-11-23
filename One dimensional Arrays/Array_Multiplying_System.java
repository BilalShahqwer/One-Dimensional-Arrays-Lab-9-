import java.util.Scanner;
public class Array_Multiplying_System {
    public static void main (String [] args){
        System.out.println("Enetr an array :");
        int [] array = new int [10] ;
        for (int i = 0 ; i < array.length ;  i++ ){
            array[i] = input.nextInt();

        }
        modify (array);
        for (int i = 0 ; i < array.length ;  i++ ){
            System.out.println(array[i]);

        }

    }
    public static Scanner input  = new Scanner (System.in);

    public static int[]  modify (int [] array){
        for (int i = 0 ; i < array.length; i++ ){
            array[i]= array[i]*3;
        }
        return array;
    }



}
