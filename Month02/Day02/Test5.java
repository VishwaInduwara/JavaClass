class Testone {
  public static void main(String args[]) {

    String[] cars = {"Toyota" , "BMW" , "Ford" , "Nissan"};
    
    System.out.println ("My Favorite Car is : " + cars[0]);
    System.out.println ("Array Length : " + cars.length);

    cars[0] = "Benz" ;
    
    System.out.println("Car : " + cars[0]);
    System.out.println("Array Length : " + cars.length);


  }
}