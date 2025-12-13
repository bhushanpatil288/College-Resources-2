import java.util.Scanner;
public class Factorial {

  static int fact(int num){
    if (num == 0){
      return 1;
    }

    return num * fact(num-1);
  }

  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);

    System.out.print("Enter the number: ");
    int n = scanner.nextInt();
    scanner.nextLine();
    
    int ans = fact(n);

    System.out.println("Factorial: " + ans);



    scanner.close();
  }
}
