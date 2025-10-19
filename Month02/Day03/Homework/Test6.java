class Bird {
  void fly() {
    System.out.println("Bird is flying");
  }
  
  void sing(String song) {
    System.out.println("Bird sings: "+song);


  }
} 

class Test{
  public static void main(String args[]) {
    Bird b=new Bird();
    b.fly();
    b.sing("Tweet Tweet");

  }
}