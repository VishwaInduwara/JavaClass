class Student {
  void studentDetails() {
    int age = 20 ;
      for(int i=0 ; i<10 ; i++){ 
        System.out.println("Student age : " + age);
      }
  }
}

class Testtwo{
  public static void main(String args[]) {
    Student st= new Student ();
    st.studentDetails();

  }
}