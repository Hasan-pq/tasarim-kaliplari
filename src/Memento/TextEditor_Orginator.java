package Memento;

public class TextEditor_Orginator {

    String text_state ="";

    public void write(String text){
        this.text_state += text;
    }
    public Memento save(){
        return new Memento(text_state);
    }
    public void restore(Memento memento){
        this.text_state = memento.getText_state();
    }

    public String getText_state(){
        return this.text_state;
    }


}
