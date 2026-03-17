 interface musicplayer {
    void on ();
    void off ();
    void play();
    void stop();
 }
 public class music implements musicplayer {
    public void on() {
        System.out.println("Music player is ON");
    }
    public void off() {
        System.out.println("Music player is OFF");
    }
    public void play() {
        System.out.println("Playing music...");
    }
    public void stop() {
        System.out.println("Music stopped.");
    }
    public static void main(String[] args) {
        music myMusicPlayer = new music();
        myMusicPlayer.on();
        myMusicPlayer.play();
        myMusicPlayer.stop();
        myMusicPlayer.off();
    }}


    

