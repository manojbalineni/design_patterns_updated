package Structural.memento;

class TextEditor {
    private String content;

    public void type(String words) {
        content += words;
    }

    public String getContent() {
        return content;
    }

    // Save current state to Memento
    public EditorMemento save() {
        return new EditorMemento(content);
    }

    // Restore state from Memento
    public void restore(EditorMemento memento) {
        content = memento.getContent();
    }
}