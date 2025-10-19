class Lamp{
  void turnOn(){
    System.out.println("Lamp is ON");
  }

  void setBrightness(int level){
    System.out.println("Brightness set to: "+level+ "%");
  }
}

class Test{
  public static void main(String args[]){
    Lamp x = new Lamp();
    x.turnOn();
    x.setBrightness(75);



  }
}