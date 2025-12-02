import java.util.ArrayList;
import java.util.List;

// Общий интерфейс
interface FileSystemItem {
    void show(String indent);
}

// Лист — обычный файл
class FileItem implements FileSystemItem {
    private String name;

    public FileItem(String name) {
        this.name = name;
    }

    @Override
    public void show(String indent) {
        System.out.println(indent + "- File: " + name);
    }
}

// Композит — директория, содержащая другие элементы
class Directory implements FileSystemItem {
    private String name;
    private List<FileSystemItem> children = new ArrayList<>();

    public Directory(String name) {
        this.name = name;
    }

    public void add(FileSystemItem item) {
        children.add(item);
    }

    @Override
    public void show(String indent) {
        System.out.println(indent + "+ Dir: " + name);
        for (FileSystemItem item : children) {
            item.show(indent + "   ");
        }
    }
}

// Тест
public class CompositeExample {
    public static void main(String[] args) {

        Directory root = new Directory("root");
        Directory docs = new Directory("Documents");
        Directory pics = new Directory("Pictures");

        FileItem file1 = new FileItem("notes.txt");
        FileItem file2 = new FileItem("photo.jpg");

        docs.add(file1);
        pics.add(file2);

        root.add(docs);
        root.add(pics);

        root.show("");
    }
}

