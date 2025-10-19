class Lion{
  void getAge(int age){
    System.out.println(age);
  }
  String getName(){
    return "Lion";
  }
}

class Test {
  public static void main(String[] args){
    Lion myLion = new Lion();
    String lionName = myLion.getName();
    
    System.out.println(lionName);
    myLion.getAge(14);        
  }
}
