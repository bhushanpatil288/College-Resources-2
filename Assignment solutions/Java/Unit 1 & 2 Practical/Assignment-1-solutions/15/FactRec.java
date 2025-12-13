import java.util.Scanner;


public class FactRec {

  static int fact(int n){
    if (n == 0){
      return 1;
    }
    return fact(n-1) * n;
  }

  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);

    System.out.print("Enter the number: ");
    int n = scanner.nextInt();
    scanner.nextLine(); 

    int ans = fact(n);

    System.out.println(ans);


    scanner.close();
  }
}
