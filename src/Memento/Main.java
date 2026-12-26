package Memento;

public class Main {
    public static void main(String[] args){
        TextEditor_Orginator textEditorOrginator = new TextEditor_Orginator();
        History_Caretaker historyCaretaker = new History_Caretaker();

        textEditorOrginator.write("hello");
        historyCaretaker.save(textEditorOrginator.save());
        textEditorOrginator.write("world");

        System.out.println(textEditorOrginator.getText_state());
        textEditorOrginator.restore(historyCaretaker.undo());
        System.out.println(textEditorOrginator.getText_state());

    }
}
