package Structural.observer;

import java.util.ArrayList;
import java.util.List;

// Concrete Subject
class YouTubeChannel implements Subject {
    private List<Observer> subscribers = new ArrayList<>();
    private String channelName;

    public YouTubeChannel(String channelName) {
        this.channelName = channelName;
    }

    @Override
    public void subscribe(Observer observer) {
        subscribers.add(observer);
    }

    @Override
    public void unsubscribe(Observer observer) {
        subscribers.remove(observer);
    }

    @Override
    public void notifyObservers(String message) {
        for (Observer subscriber : subscribers) {
            subscriber.update(channelName + " uploaded: " + message);
        }
    }

    // When new video is uploaded
    public void uploadVideo(String videoTitle) {
        System.out.println(channelName + " uploaded new video: " + videoTitle);
        notifyObservers(videoTitle);
    }
}