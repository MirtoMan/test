package it.unical.gestore.model;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.io.*;

public class FileManager {

    public static boolean checkUser(String u, String p) {
        try {
            List<String> lines = Files.readAllLines(
                    Paths.get("src/main/resources/users.txt")
            );
            for (String line : lines) {
                String [] parts = line.split(";");
                if (parts[0].equals(u) && parts[1].equals(p)) {
                    return true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public static List<Book> loadUserBooks(String username) {
        List<Book> userBooks = new ArrayList<>();
        try {
            BufferedReader reader = new BufferedReader(new FileReader(Paths.get("src/main/resources/books.txt").toFile()));
            String line;
            while ((line = reader.readLine()) != null) {

                String [] parts = line.split(";");
                if (parts[0].equals(username)) {

                    Book b = new Book(parts[1],parts[2],parts[3], parts[4], parts[5]);
                    userBooks.add(b);
                }
            }
            return userBooks;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return userBooks;
    }
}
