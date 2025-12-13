class Student{
  String name;
  int rollNo;

  Student(String name, int rollNo){
    this.name = name;
    this.rollNo = rollNo;
  }
  
  void displayDetails(){
    System.out.println("Name: " + this.name);
    System.out.println("Roll Number: " + this.rollNo);
  }

  public static void main(String[] args){
    Student st1 = new Student("Mayur", 49);
    Student st2 = new Student("Bhushan", 21);
    st1.displayDetails();
    st2.displayDetails();
  }
}