class Main {
  public static void main(String[] args) {
  
    int[] numbers = { 12,52,63,7,5,46,97,98,99};
    int sum = 0;
    
    for (int i : numbers) {
      System.out.println(i);
      sum += i;
    } 
  
    System.out.println("Sum of the numbers" + sum);

  }
}