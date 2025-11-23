import java.util.Scanner;

public class Food_Rating_System {
    public static Scanner input = new Scanner (System.in);
    public static void main(String[] args) {
        int [] rating = new int [40];
        int [] frequency = new int [11];
        int sum = 0;
        int ratings = 0;
        for (int i = 0 ; i < rating.length ; i++){
            System.out.println("Enter the rating of the food on the scale of (1-10) :\n Response "+i);
            
            ratings = input.nextInt();
            if (ratings >10 || ratings < 1){
                System.out.println("INVALID INPUT!");
                i=i-1;
                continue;
            }
            else 
            rating[i]=ratings;
            sum += ratings;
            frequency[ratings] = frequency[ratings]+1;
        }
        double average = sum /  40.0 ;
        System.out.println("------------------> Frequency Poll <------------------------");
         for (int r = 1; r <= 10; r++) {
            System.out.println("Rating " + r + " appears " + frequency[r] + " times.");
        }
        System.out.println("------------------------------------------------------------");
        int maxValue = 0;
        int minValue = 1 ;
        for (int i =0 ; i < rating.length; i ++){
            if (maxValue < rating[i]){
                maxValue= rating[i];
            }
            if (minValue> rating[i]){
                minValue= rating[i];
            }
        }
        System.out.println("The maximun rating of the poll is "+maxValue+ "\nThe minimum value of the poll is "+ minValue+"\nThe average value is "+ average);
}    
}
