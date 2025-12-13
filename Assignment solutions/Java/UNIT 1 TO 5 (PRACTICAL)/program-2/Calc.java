import java.util.Scanner;

public class Calc{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        float num1 = takeInput("num1", scan);
        float num2 = takeInput("num2", scan);

        add(num1, num2);
        sub(num1, num2);
        mul(num1, num2);
        div(num1, num2);
        scan.close();
    }

    public static float takeInput(String num, Scanner scan){
        System.out.print("Enter " + num + " :");
        float userInput = scan.nextFloat();
        return userInput;
    }

    public static void add(float num1, float num2){
        System.out.println("Sum of " + num1 + "+" + num2 + " is: " + (num1+num2));
    }

    public static void sub(float num1, float num2){
        System.out.println("substraction of " + num1 + "-" + num2 + " is: " + (num1-num2));
    }

    public static void mul(float num1, float num2){
        System.out.println("multiplication of " + num1 + "*" + num2 + " is: " + (num1*num2));
    }

    public static void div(float num1, float num2){
        if (num2 == 0){
            System.out.println("Error: Cannot divide by zero!");
        } else {
            System.out.println("Division of " + num1 + "/" + num2 + " is: " + (num1/num2));
        }

    }
}
