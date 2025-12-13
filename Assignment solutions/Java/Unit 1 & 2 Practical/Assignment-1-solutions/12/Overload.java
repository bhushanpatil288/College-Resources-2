class Overload {
  
  void add(int a, int b){
    int sum = a + b;
    System.out.println("Int Sum: " + sum);
  }
  void add(double a, double b){
    double sum = a + b;
    System.out.println("Double Sum: " + sum);
  }

  public static void main(String[] args){
    Overload o = new Overload();

    o.add(10, 20);
    o.add(20.20, 100.2);

  }
}
