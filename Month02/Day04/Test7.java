class Greeter {
  String getGreeting(String name) {
    String x = "Hello " + name;
    return x;
  }
}

class Test{
  public static void main(String args[]){
    Greeter gt = new Greeter();
    String result = gt.getGreeting("Kamal !!");
    System.out.println("The Greeting is: " + result);


  }
}