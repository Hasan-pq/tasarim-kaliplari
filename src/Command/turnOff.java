

public class turnOff implements command{

    private television television ;

    public turnOff(television television){
        this.television = television;
    }

    @Override
    public void execute() {

        television.turnOff();
    }


}