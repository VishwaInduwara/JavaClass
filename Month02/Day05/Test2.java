class Calculator{

  void add(int a,int b) {
    System.out.println("Answer:"+(a+b));
  }

  void subtract(int a,int b){
    System.out.println("Answer:"+(a-b));
  }

  void multiply(int a,int b){
    System.out.println("Answer:"+ (a*b));
  }

  void divide(int a,int b){
    if(b!=0){
      System.out.println("Answer:"+(a/b));
    }else{
      System.out.println("Cannot divide by zero!");
    }
  }
}                   
