package Behavioural.facade;

public class FacadePatternDemo {
    public static void main(String[] args) {
        // Create subsystem instances
        DVDPlayer dvd = new DVDPlayer();
        Projector projector = new Projector();
        SoundSystem sound = new SoundSystem();

        // Create the facade
        HomeTheaterFacade homeTheater = new HomeTheaterFacade(dvd, projector, sound);

        // Client interacts with the facade instead of subsystems directly
        homeTheater.watchMovie("Inception");
        homeTheater.endMovie();
    }
}
