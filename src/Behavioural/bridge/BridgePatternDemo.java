package Behavioural.bridge;

public class BridgePatternDemo {
    public static void main(String[] args) {
        Device tv = new TV();
        Device radio = new Radio();

        RemoteControl tvRemote = new AdvancedRemoteControl(tv);
        tvRemote.turnOn();
        tvRemote.setVolume(15);
        tvRemote.turnOff();

        System.out.println();

        RemoteControl radioRemote = new AdvancedRemoteControl(radio);
        radioRemote.turnOn();
        radioRemote.setVolume(5);
        ((AdvancedRemoteControl) radioRemote).mute();
        radioRemote.turnOff();
    }
}