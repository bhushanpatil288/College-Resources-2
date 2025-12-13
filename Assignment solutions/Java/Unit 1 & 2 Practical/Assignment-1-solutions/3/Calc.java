import java.util.Scanner;
public class Calc {
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);

    int choice = 1;

    do {
      System.out.println("\n");
      System.out.println("1. Perform addition");
      System.out.println("2. Perform subtraction");
      System.out.println("3. Perform multiplication");
      System.out.println("4. Perform Division");
      System.out.println("5. Perform Modulus Operation");
      System.out.println("0: Exit this program");
      System.out.print("Enter your choice: ");
      choice = scanner.nextInt();
      scanner.nextLine();
      System.out.println("");

      switch (choice) {
        case 1:{
          System.out.print("Enter the first number: ");
          float a = scanner.nextFloat();
          scanner.nextLine();
          System.out.print("Enter the second number: ");
          float b = scanner.nextFloat();
          scanner.nextLine();
          float ans = a + b;
          System.out.println("Addition of both numbers is : " + ans);
          break;
        }
        case 2:{
          System.out.print("Enter the first number: ");
          float a = scanner.nextFloat();
          scanner.nextLine();
          System.out.print("Enter the second number: ");
          float b = scanner.nextFloat();
          scanner.nextLine();
          float ans = a - b;
          System.out.println("Subtraction of both numbers is : " + ans);
          break;
        }
        case 3:{
          System.out.print("Enter the first number: ");
          float a = scanner.nextFloat();
          scanner.nextLine();
          System.out.print("Enter the second number: ");
          float b = scanner.nextFloat();
          scanner.nextLine();
          float ans = a * b;
          System.out.println("Multiplication of both numbers is : " + ans);
          break;
        }
        case 4:{
          System.out.print("Enter the first number: ");
          float a = scanner.nextFloat();
          scanner.nextLine();
          System.out.print("Enter the second number: ");
          float b = scanner.nextFloat();
          scanner.nextLine();
          float ans = a / b;
          System.out.println("Division of both numbers is : " + ans);
          break;
        }
        case 5:{
          System.out.print("Enter the first number: ");
          float a = scanner.nextFloat();
          scanner.nextLine();
          System.out.print("Enter the second number: ");
          float b = scanner.nextFloat();
          scanner.nextLine();
          float ans = a % b;
          System.out.println("Remaineder : " + ans);
          break;
        }
        case 0:{
          break;
        }
      
        default:
          System.out.println("Invalid choice");
          break;
      }
    } while (choice != 0);

    scanner.close();
  }
}
