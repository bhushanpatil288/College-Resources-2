import java.util.Scanner;

public class Fib {
  static int fibRec(int n){
    if(n <= 1){
      return n;
    } else {
      return (fibRec(n-1) + fibRec(n-2));
    }
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);

    System.out.print("Enter the number: ");
    int n = scanner.nextInt();
    scanner.nextLine(); 

    for (int i = 0; i < n; i++){
      System.out.print(fibRec(i) + " ");
    }

    System.out.println("");



    scanner.close();
  }
}