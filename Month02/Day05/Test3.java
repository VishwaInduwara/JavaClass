class Dog{
  void dogName(String Name,int Age){ 
    if(Age>20){
      System.out.println(Name + "says WOOF WOOF");
    }else{
      System.out.println(Name + "says woof woof");
    }
  }
}
class Test{
  public static void main(String args[]){
    Dog x = new Dog();
    x.dogName("sport",21);
    x.dogName("spike",19);
    x.dogName("lady",25);

  }
}
