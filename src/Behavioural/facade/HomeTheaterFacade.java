package Behavioural.facade;

// Facade
// Simplifies the process of using the subsystems
public class HomeTheaterFacade {
    private DVDPlayer dvdPlayer;
    private Projector projector;
    private SoundSystem soundSystem;

    public HomeTheaterFacade(DVDPlayer dvdPlayer, Projector projector, SoundSystem soundSystem) {
        this.dvdPlayer = dvdPlayer;
        this.projector = projector;
        this.soundSystem = soundSystem;
    }

    // Simplified method for starting a movie
    public void watchMovie(String movie) {
        System.out.println("\nGet ready to watch a movie...");
        projector.on();
        projector.wideScreenMode();
        soundSystem.on();
        soundSystem.setSurroundSound();
        dvdPlayer.on();
        dvdPlayer.play(movie);
    }

    // Simplified method for ending a movie
    public void endMovie() {
        System.out.println("\nShutting movie theater down...");
        dvdPlayer.off();
        soundSystem.off();
        projector.off();
    }
}
