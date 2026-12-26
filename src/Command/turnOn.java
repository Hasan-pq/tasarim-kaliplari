
public class turnOn implements command{

    private television television ;

    public turnOn(television television){
        this.television = television;
    }

    @Override
    public void execute() {

        television.turnOn();
    }


}