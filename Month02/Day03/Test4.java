class Car {
  void carDetails (){
    int EngineCC = 1000;
    if(EngineCC > 1500){
      System.out.println("Powerfull Car");
    } else {
        System.out.println("Not a Powerfull Car");  
      }
  }

  void brandDetails () {
    
    System.out.println("BMW");


  }
}

class Testone {
  public static void main(String args[]){
    Car mp = new Car();
    mp.carDetails();
    mp.brandDetails();


  }
}

