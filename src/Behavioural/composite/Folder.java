package Behavioural.composite;

import java.util.ArrayList;
import java.util.List;

class Folder implements FileSystem {
    private String name;
    private List<FileSystem> contents = new ArrayList<>();

    public Folder(String name) {
        this.name = name;
    }

    public void add(FileSystem fs) {
        contents.add(fs);
    }

    public void remove(FileSystem fs) {
        contents.remove(fs);
    }

    @Override
    public void showDetails() {
        System.out.println("Folder: " + name);
        for (FileSystem fs : contents) {
            fs.showDetails();
        }
    }
}
