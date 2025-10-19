class Student{
  void study() {
  int i=10;
    for( i=0 ; i<=10 ; i++){


      System.out.println(i +" Student is studying");



    }
  }
}

class Test{  
  public static void main(String[]args){
    Student x=new Student();
    x.study();
  }
}