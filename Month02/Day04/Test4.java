class Lion{
  int getAge(){
    return 10;
  }
  String getName(){
    return "Lion";
  }
}

class Test {
  public static void main(String[] args){
    Lion myLion = new Lion();
    String lionName = myLion.getName();
    int lionAge = myLion.getAge();
    System.out.println(lionName);
    System.out.println(lionAge);
       
  }
}
