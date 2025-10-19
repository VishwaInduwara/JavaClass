class Door{
  void open(){
    System.out.println("Door is open");
  }

  void close(){
    System.out.println("Door is closed");
  }

  void knock(int times){
    System.out.println("Knocked "+times+ " times");
  }
}

class Test{
  public static void main(String args[]){
    Door d = new Door();
    d.open();
    d.knock(2);
    d.close();

  }
}