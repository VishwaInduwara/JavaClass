class Camera{
  void clickPhoto(String objectName){
    System.out.println("Photo clicked of: " + objectName);
  }

  void zoom(int level){
    System.out.println("Zoom level set to: "+ level);
  }
}

class Test{
  public static void main(String args[]){
    Camera c= new Camera();
    c.zoom(3);
    c.clickPhoto("Mountain");
  }
}