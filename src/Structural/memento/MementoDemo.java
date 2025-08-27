package Structural.memento;

public class MementoDemo {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        History history = new History();

        editor.type("Hello ");
        history.save(editor);

        editor.type("World!");
        history.save(editor);

        System.out.println("Current content: " + editor.getContent());

        history.undo(editor);
        System.out.println("After undo: " + editor.getContent());

        history.undo(editor);
        System.out.println("After second undo: " + editor.getContent());
    }
}
