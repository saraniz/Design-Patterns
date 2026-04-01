package Structural.Composite;

public class Main {
    public static void main(String[] args) {

        // Create some files
        FileSystemComponent file1 = new File("document.txt", 1024);
        FileSystemComponent file2 = new File("image.jpg", 2048);

        // Create a directory and add files to it
        Directory directory = new Directory("My Documents");
        directory.addComponent(file1);
        directory.addComponent(file2);

        // Display the directory structure
        directory.display();
    }
}
