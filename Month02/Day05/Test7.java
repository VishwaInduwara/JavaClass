class Lamp{
  Boolean isOn;
  void turnOn() {
    isOn = true;
    System.out.println("Light on? "+ isOn);
  }
    void turnoff() {
      isOn = false;
      System.out.println("Light on? " + isOn);
   }
}

class Test{
  public static void main(String args[]){
    Lamp led = new Lamp();
    Lamp halogen = new Lamp();
  
    led.turnOn();
    halogen.turnoff();
  }
}