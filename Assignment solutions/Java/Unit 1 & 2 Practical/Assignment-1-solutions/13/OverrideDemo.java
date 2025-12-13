class Animal{
  void makeSound(){
    System.out.println("Animal makes a sound");
  }
}

class Cat extends Animal{
  @Override
  void makeSound(){
    System.out.println("Meow...");
  }
}

class OverrideDemo{
  public static void main(String[] args){
    Cat tom = new Cat();

    tom.makeSound();
  }
}