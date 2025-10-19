class Dog {
  void getSound(String sound) {
    System.out.println("Sound of the Dog : " + sound);

  }
}

class Test {
  public static void main(String args[]) {
    Dog myDog = new Dog();
    myDog.getSound("Boow");
 
    Dog x = new Dog();
    x.getSound("Grr");
  
    Dog y = new Dog();
    y.getSound("Woof");

  }
}