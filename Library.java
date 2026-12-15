import java.io.File; 
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.List;
import java.util.Scanner;

/**
 * The Library class. Handles storage and retrieval of books.
 *
 * @author Alex Behling
 * @email abehling@mtu.edu

 * @date 12/14/2026
 */

public class Library{
    private List<Book> Book;
    public Library() { 
        Book = new ArrayList<>();
    } 

    /**
     * Loading books from a given file.
     * @param filename File
     * 
     */

        public void loadBooks(String filename) throws FileNotFoundException {

            Book.clear();
            
        }




}