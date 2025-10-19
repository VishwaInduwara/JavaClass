class Lion{
  int getAge(){
    return 10;
  }
}

class Test {
  public static void main(String[] args){
    Lion myLion = new Lion();
    int lionAge = myLion.getAge();
    System.out.println(lionAge);
      if(lionAge<25) {
         System.out.println("Young"); 
      }else{
         System.out.println("OLD");
      }
       
  }
}
