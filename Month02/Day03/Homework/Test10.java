class MusicPlayer {
  void PlaySong(String name) {
    System.out.println("Playing song: "+ name);
  }

  void increaseVolume(int level) {
    System.out.println("Volume increased to: "+ level);
  } 
}

class Test{
  public static void main(String args[]){
    MusicPlayer mp = new MusicPlayer();
    mp.PlaySong("Shape of you");
    mp.increaseVolume(7);



  }
} 











