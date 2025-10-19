class Radio {
  void turnOn() {
    System.out.println("Radio is ON");
  }

  void playChannel(int channel) {
    System.out.println("Playing channel number: " + channel);
  }
}

class Test{
  public static void main(String args[]){
    Radio r = new Radio();
    r.turnOn();
    r.playChannel(5);
  }
}