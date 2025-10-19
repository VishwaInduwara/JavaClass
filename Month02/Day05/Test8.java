class Multiplication{

  int getArea(int x,int y){
    int area = multiply(x,y);
    return area;
  }

  int multiply(int n , int m) {
    int mul = n*m;
    return mul;
  }
}

class Test{
  public static void main(String args[]){

    Multiplication m= new Multiplication();
    System.out.println("Multiplication :"+ m.getArea(10,30));

  }
}