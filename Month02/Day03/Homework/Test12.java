class Laptop{
  void boot(){
    System.out.println("Laptop is booting up...");
  }

  void runApp(String appName){
    System.out.println("Running application: " + appName);
  }
}

class Test{
  public static void main(String args[]){
    Laptop lap = new Laptop();
    lap.boot();
    lap.runApp("Eclipse IDE");
  }
}