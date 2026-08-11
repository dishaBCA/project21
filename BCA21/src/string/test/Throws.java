package string.test;

import java.io.FileReader;
import java.io.FileNotFoundException;

public class Throws {
    static void readFile() throws FileNotFoundException {
        FileReader fr = new FileReader("sample.txt");

    }
    public static void main(String[] args) {
        try {
            readFile();
            System.out.println("file opened");
        }
        catch(FileNotFoundException e) {
            System.out.println("file not found");
        }
        System.out.println("Done");
    }
}
