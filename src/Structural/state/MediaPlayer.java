package Structural.state;

public class MediaPlayer {
    private State state;

    public MediaPlayer() {
        this.state = new PausedState(); // default state
    }

    public void setState(State state) {
        this.state = state;
    }

    public void pressPlay() {
        state.pressPlay(this);
    }
}