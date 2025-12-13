import java.util.Scanner;
public class Largest{
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    System.out.print("Number 1: ");
    int a = scanner.nextInt();
    scanner.nextLine();

    System.out.print("Number 2: ");
    int b = scanner.nextInt();
    scanner.nextLine();

    System.out.print("Number 3: ");
    int c = scanner.nextInt();
    scanner.nextLine();

    if (a > b && a > c){
      System.out.println("Number 1: " + a + " is biggest");
    } else if (b > a && b > c){
      System.out.println("Number 2: " + b + " is biggest");
    } else {
      System.out.println("Number 3: " + c + " is biggest");
    }

    scanner.close();
  }
}