class MobilePhone {
  void cameraDetails() {
    int price = 10;
    if (price > 20000) {
      System.out.println("Good Camera");
    }else {
      System.out.println("Bad Camera");
    }
  }
  void brandDetails() {
    System.out.println("IPhone");
  }
}

class Test3 {
  public static void main(String args[]) {
    
    MobilePhone mp= new MobilePhone() ;
    mp.cameraDetails();
    mp.brandDetails();

    mp.cameraDetails();
    mp.brandDetails();
  }
}




