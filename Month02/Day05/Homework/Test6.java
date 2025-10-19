class Test{
  public static void main(String args[]){
   
    String out="0";
    int x=7 , y=8;
    if (x<=6){
      if (y>0){
        if(x>y){
          out += "1";
        } else {
          out += "2";
        }
      } else {
        out += "3";
      }
    } else {
      out += "4";
    }
    System.out.println(out);
  }
}