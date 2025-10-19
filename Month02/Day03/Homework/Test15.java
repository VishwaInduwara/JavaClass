class Book {
  void open(){ 
    System.out.println("Book is opened");
  }

  void readPage(int page){
    System.out.println("Reading page number: " +page);
    }

  void close(){
    System.out.println("Book is closed");
  }
}

class Test{
  public static void main(String args[]){
    Book b = new Book();
    b.open();
    b.readPage(12);
    b.close();
    b.open();
    b.close();
  }
}

  