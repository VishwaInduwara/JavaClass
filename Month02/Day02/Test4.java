class Testone {
  public static void main(String args[]) {
 
    String[] a= new String[4];
      a[0] = "Apple";
      a[1] = "Mango";
      a[2] = "Grapes";
      a[3] = "Organge";

      System.out.print( "Fruits : ");
     
      for( int i=0 ; i< a.length ; i++) {   
        System.out.print(a[i] + " " );


      }
     
        System.out.println();

    String[] cars = {"Toyota" , "BMW" , "Ford" , "Nissan"};
    System.out.println ("My Favorite Car is : " + cars[1]);



  }
}