import java.util.Scanner;
public class Si {
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);

    System.out.print("Enter the principal: ");
    double p = scanner.nextDouble();

    System.out.print("Enter the rate: ");
    double r = scanner.nextDouble();

    System.out.print("Enter the time(in years): ");
    double t = scanner.nextDouble();

    double simpleInterest = (p*r*t)/100;

    System.out.println("Simple interest: " + simpleInterest);

    


    scanner.close();
  }
}
