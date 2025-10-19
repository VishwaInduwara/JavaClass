class Fan{
  void rotate(){
    System.out.println("Fan is rotating");
  }
}

class Test{
  public static void main(String args[]){
    Fan myFan=new Fan();
    myFan.rotate();
  }
}