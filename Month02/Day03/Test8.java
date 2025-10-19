class Dog {
  void getDetails(String sound , int age) {
    System.out.println("Sound of the Dog : " + sound);
    System.out.println("Age of the Dog : " + age);

  }
}

class Test {
  public static void main(String[] args) {
    Dog myDog = new Dog();
    myDog.getDetails(4 , "aaa");

  }
}