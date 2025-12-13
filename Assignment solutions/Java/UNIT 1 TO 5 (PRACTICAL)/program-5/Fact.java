import java.util.Scanner;

public class Fact{
    public static void main(String [] args){
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter the number to check the factorial: ");
        int num = scan.nextInt();

        long fact = 1;

        int count = 1;

        if (num < 0){
            System.out.println("Please don't enter negative numbers!");
        } else {
            while(count <= num){
                fact = fact * count;
                count++;
            }
            System.out.println("Factorial of " + num + " is: " + fact);
        }
        scan.close();
    }
}
