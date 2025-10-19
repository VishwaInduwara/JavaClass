class Main {
  public static void main(String[] args) {
  
  int[] [] twoArray = new int[2] [3];
    twoArray[0][0] = 1;
    twoArray[0][1] = 1;
    twoArray[0][2] = 1;

    twoArray[1][0] = 2;
    twoArray[1][0] = 2;
    twoArray[1][2] = 2;
   
  for(int[] array : twoArray) { 
    for(int j : array) {
      System.out.println(array [j] );

    }

  }



  }
}