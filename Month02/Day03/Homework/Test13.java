class Alarm{
 void setAlarm(String time){
    System.out.println("Alarm set for: " + time);
  }

  void stopAlarm(){
    System.out.println("Alarm stopped");
  }
}

class Test{
  public static void main(String args[]){
    Alarm a = new Alarm();
    a.setAlarm("6:30 AM");
    a.stopAlarm();
  }
}