import java.util.Scanner;

public class EvenOdd {
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);

    System.out.print("Enter the number: ");
    int input = scanner.nextInt();
    scanner.nextLine();

    if(input%2 == 0){
      System.out.println("It's an even number!");
    } else {
      System.out.println("It's an odd number!");
    }

    scanner.close();
  }
}
