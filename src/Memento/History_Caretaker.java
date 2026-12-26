package Memento;

import java.util.Stack;

public class History_Caretaker {

    public Stack<Memento> history = new Stack<>();

    public void save(Memento memento){
        history.push(memento);
    }

    public Memento undo(){
        if(history == null){
            return null;
        }
        return history.pop();

    }


}
