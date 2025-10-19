class Calculator {
  int add (int x , int y) {
    int sum = x + y;
    return sum;
  }
}

class Test{
  public static void main(String args[]){
  Calculator c = new Calculator();
    
    int result = c.add(5,6);
   
    System.out.println("The sum is: " + result);
  }
}