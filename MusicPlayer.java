interface MusicPlayer {
void on();
void off();
void play();
void stop();
}

interface VideoPlayer{
void on();
void off();
void play();
void stop();
void changeContrast(int x);
void changeBrightness(int x);
}

class iPod implements MusicPlayer, VideoPlayer{
public void on(){
System.out.println(" MP3 Player is ON");
}
public void off(){
System.out.println("MP3 is off");
}
public void play(){
System.out.println( "MP3 Player is playing");
}
public void stop(){
System.out.println(" MP3 Player is stopped");
}
public void changeContrast(int x){
System.out.println("Contrast Changed by " + x);
}
public void changeBrightness(int x){
System.out.println("Brightness Changed by " + x);
}}

class InnerMusicPlayer {

    public static void main(String[] args){
        iPod obj = new iPod();
        obj.on();
        obj.off();
        obj.changeBrightness(5);
        obj.changeContrast(10);
    }
}