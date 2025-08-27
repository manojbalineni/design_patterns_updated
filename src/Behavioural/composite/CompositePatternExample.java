package Behavioural.composite;

public class CompositePatternExample {
    public static void main(String[] args) {
        // Creating leaf objects
        File file1 = new File("Resume.docx");
        File file2 = new File("Photo.png");
        File file3 = new File("Notes.txt");

        // Creating composite objects
        Folder personalFolder = new Folder("Personal");
        Folder workFolder = new Folder("Work");

        // Building the hierarchy
        personalFolder.add(file1);
        personalFolder.add(file2);

        workFolder.add(file3);
        workFolder.add(personalFolder); // Nested folder

        // Client sees all as FileSystem
        workFolder.showDetails();
    }
}