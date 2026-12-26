package Memento;

public class Memento {
    private final String text_state;

    public Memento(String textState) {
        text_state = textState;
    }
    public String getText_state(){
        return this.text_state;
    }

}
