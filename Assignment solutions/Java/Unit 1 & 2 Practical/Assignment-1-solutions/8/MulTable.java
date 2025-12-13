import java.util.Scanner;
public class MulTable {
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);

    System.out.print("Enter the number: ");
    int n = scanner.nextInt();
    scanner.nextLine();

    for(int i = 1; i <= 10; i++){
      System.out.println( n + " X " + i + " = " + i*n);
    }



    scanner.close();
  }
}
