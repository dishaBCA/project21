package string.test;

import java.io.FileReader;
import java.io.FileNotFoundException;


public class Exception {
    public static void main(String[] args) {
        try{
            FileReader fr = new FileReader("abc.txt");

        }
        catch(FileNotFoundException e) {
            System.out.println("Files not found");
        }
    }
}
