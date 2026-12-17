package design.patterns.structural.composite;

import java.util.ArrayList;
import java.util.List;

public class Folder implements FileSystemItem {
    private final List<FileSystemItem> children = new ArrayList<>();

    public void add(FileSystemItem child) {
        children.add(child);
    }

    @Override
    public int getSize() {
        return children.stream().reduce(0,
                (accumulator, item) -> accumulator + item.getSize(), Integer::sum);
    }
}
