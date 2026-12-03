package fundamentals;

import java.util.Scanner;
public class Main {
    public static void main (String[] args){
        Scanner scanner= new Scanner(System.in);
        int x;
        System.out.println("Please enter a number");
        x=scanner.nextInt();
        if(x%2 == 0){
            System.out.println("The number " + x +" is an even number");
        }
        else{
            System.out.println("The number " + x +" is an odd number");
        }
    scanner.close();
    }
}
