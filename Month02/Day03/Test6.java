class Cat {
  void sound(){
    System.out.println("Sound of cat");
  }
  void run(){
    System.out.println("Cat run");
  }
}

class Test {
  public static void main(String arge[]) {
    
    Cat myCat = new Cat();
    myCat.sound();
    
    Cat x = new Cat();
    myCat.sound();
    
    Cat y = new Cat();
    myCat.sound();

          

  }
}