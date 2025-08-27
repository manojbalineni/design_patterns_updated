package Structural.state;

// Playing State
public class PlayingState implements State {
    @Override
    public void pressPlay(MediaPlayer player) {
        System.out.println("Pausing the music...");
        player.setState(new PausedState());
    }
}
