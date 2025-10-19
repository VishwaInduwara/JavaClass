class Pen{
  void write(String word){
    System.out.println("Pen is writing: "+word);
  }

  void refill(String color){
    System.out.println("Pen refilled with: " + color + " ink");
  }
}

class Test{
  public static void main(String args[]){
    Pen p= new Pen();
    p.refill("blue");
    p.write("Hello Students!");
  }
}
