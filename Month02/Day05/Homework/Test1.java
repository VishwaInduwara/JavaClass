class Testone{
  public static void main(String args[]){
    int x=1;
    int y=1;
    int z=x++;
    int a=--y;
  
    System.out.println(x+ " "+y+ " " +z+ " "+a);

    int b = z--;
    b+=++z;

    System.out.println(b);
  }
}