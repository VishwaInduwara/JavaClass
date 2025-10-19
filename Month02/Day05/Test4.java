class Cat{
  String name= "kiti";
  int age=10;

  void catDetails(){
    System.out.println("Name of the cat :"+name);
    System.out.println("Age of the cat :"+age);
  }

}

Class Test{
 public static void main(String args[]){
   Cat x=new Cat(); 
   x.catDetails();


  }
}