class Student {
    String name;
    int rollNo;

    Student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }
}

class DisplayStudent{
  void showDetails(Student st){
    System.out.println("Name: " + st.name);
    System.out.println("Roll No: " + st.rollNo);
  }
}


public class PassObject {
  public static void main(String[] args){
    Student st = new Student("Mayur", 21);

    DisplayStudent d = new DisplayStudent();

    d.showDetails(st);
  }
}
