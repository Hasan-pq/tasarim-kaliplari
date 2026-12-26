public class Main {
    public static void main(String[] args) {
        television tv = new television();
        command turnOnCommand = new turnOn(tv);
        command turnOffCommand = new turnOff(tv);

        remoteControl remote = new remoteControl(turnOnCommand);
        remote.pressButton(); // Turns on the TV

        remote = new remoteControl(turnOffCommand);
        remote.pressButton(); // Turns off the TV
    }
}
