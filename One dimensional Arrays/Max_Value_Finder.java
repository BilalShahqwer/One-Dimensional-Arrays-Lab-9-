import java.util.Scanner;
public class Max_Value_Finder{
    public static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        int [] arr = new int[10];
        System.out.println("Enter an array of elements!");
        for (int i = 0 ; i < arr.length; i++){
            arr[i]=input.nextInt();

        }
        int largest = arr[0];
        for (int i = 0; i< arr.length;i++){
            if (arr[i]> largest){
                largest = arr[i];
            }
        }
        int largest2 ;
     
            if (arr[0]==largest){
                largest2 = arr[1];

            }
            else 
                largest2 = arr[0];
        
        for (int i = 0 ; i < arr.length; i ++){
            if (arr[i]!= largest){
                if (arr[i]> largest2 ){
                    largest2 = arr[i];
                }
            }
            
        }
        System.out.println("Largest = " + largest);
        System.out.println("Largest 2 =" + largest2);
    } 
        
    
}