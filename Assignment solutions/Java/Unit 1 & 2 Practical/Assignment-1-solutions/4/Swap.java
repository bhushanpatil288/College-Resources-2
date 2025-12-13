public class Swap {
  public static void main(String[] args){
    int a = 10;
    int b = 20;
    
    System.out.println("Before");
    System.out.println("A: " + a + " B: " + b + "\n");

    a = a + b;
    b = a - b;
    a = a - b;

    System.out.println("After");
    System.out.println("A: " + a + " B: " + b);
  }
}
