import java.util.Scanner;

public class MultiTable{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter the number of which table you want to print: ");
        int num = scan.nextInt();

        System.out.print("Enter the Length of the table: ");
        int len = scan.nextInt();

        for(int i = 1; i < len+1; i++){
            System.out.println(num + " X " + i + " = " + (num*i));
        }

        scan.close();
    }
}
