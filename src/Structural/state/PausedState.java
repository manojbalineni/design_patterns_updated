package Structural.state;

public class PausedState implements State {
    @Override
    public void pressPlay(MediaPlayer player) {
        System.out.println("Resuming the music...");
        player.setState(new PlayingState());
    }
}