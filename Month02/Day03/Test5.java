class Cat{
  void sound() {
    System.out.println("Sound of Cat");


  }
}

class Test {
  public static void main(String args[]) {
    Cat mycat = new Cat();
    mycat.sound();

    Cat x = new Cat();
    x.sound();  

  }
}