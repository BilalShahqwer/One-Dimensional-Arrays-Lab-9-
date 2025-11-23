import java.util.*;
public class labactivity3 {
    public static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        char [] characters = new char[10];
        int size = 0 ;
        int element = characters[0];
        char [] unique = new char [size];
        int counter = 0;

        for (int i = 0; i < characters.length;i++){
            System.out.println("A["+ i + "] = ");
            characters [i] = input.next().charAt(0);
        }
        for (int i = 0 ; i< characters.length; i++){
            for (int j = 0 ; j< characters.length;j++){
                if ( characters[i]== characters[j]){
                    counter += 1;
                }
            }
            System.out.println(characters[i]+ " occurs "+ counter + "times ");
            counter = 0;
        }
    }
}
