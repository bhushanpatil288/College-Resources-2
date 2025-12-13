import java.util.Scanner;
public class NatNumSum {
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);

    System.out.print("Enter the range for natural numbers sum: ");
    int n = scanner.nextInt();
    scanner.nextLine();

    if (n > 0){
      int sum = 0;
      for (int i = 1; i <= n; i++){
        sum+=i;
      }
      System.out.println("Sum of first " + n + " natural numbers is " + sum);
    } else {
      System.out.println("Please input valid range for natural numbers it should be > 0");
    }

    scanner.close();

  } 
}
