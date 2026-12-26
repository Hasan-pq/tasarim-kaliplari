

public class remoteControl {

    private command command;

    public remoteControl(command command) {
        this.command = command;
    }

    public void pressButton() {
        command.execute();
    }
    
}
