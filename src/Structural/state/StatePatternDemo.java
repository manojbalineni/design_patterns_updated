package Structural.state;

public class StatePatternDemo {
    public static void main(String[] args) {
        MediaPlayer player = new MediaPlayer();

        player.pressPlay(); // Resuming the music...
        player.pressPlay(); // Pausing the music...
        player.pressPlay(); // Resuming the music...
    }
}
