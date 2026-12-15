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

public class Library {
    private List<books> books;

    public Library() {
        books = new ArrayList<>();
    }

    public Library(List<books> books) {
        this.books = new ArrayList<>(books);
    }
    /**
     * Loading Books from a given file.
     * @param filename File
     * 
     */

         public void loadbooks(String fileName) {
        try (Scanner in = new Scanner(new File(fileName), "UTF-8")) {
            int count = Integer.parseInt(in.nextLine().trim());
            for (int i = 0; i < count; i++) {
                int id = Integer.parseInt(in.nextLine().trim());
                String title = in.nextLine().trim();
                String author = in.nextLine().trim();
                List<String> keywords = new ArrayList<>();
                for (String k : in.nextLine().split(",")) {
                    if (!k.isBlank()) {
                        keywords.add(k.trim());
                    }
                }
                books.add(new books(title, author, id, keywords));
            }
        } catch (FileNotFoundException e) {
            System.out.println("Could not find file: " + fileName);
        }
    }

    public List<books> getAllBooks() {
        return new ArrayList<>(books);
    }

    public void removeBook(books books) {
        books.remove(books);
    }

    public books getbooksById(int id) {
        for (books b : books) {
            if (b.getId() == id) {
                return b;
            }
        }
        return null;
    }

    public List<String> getAllKeywords() {
        List<String> all = new ArrayList<>();
        for (books b : books) {
            all.addAll(b.getKeywords());
        }
        return new ArrayList<>(Set.copyOf(all));
    }

    public List<books> getAllbooksByAuthor(String author) {
        List<books> result = new ArrayList<>();
        for (books b : books) {
            if (b.getAuthor().equalsIgnoreCase(author.trim())) {
                result.add(b);
            }
        }
        return result;
    }

    public List<books> getAllbooksWithKeyword(String keyword) {
        List<books> result = new ArrayList<>();
        for (books b : books) {
            for (String k : b.getKeywords()) {
                if (k.equalsIgnoreCase(keyword.trim())) {
                    result.add(b);
                    break;
                }
            }
        }
        return result;
    }

    public List<books> getAllbooksWithTitleLike(String search) {
        List<books> result = new ArrayList<>();
        for (books b : books) {
            if (b.getTitle().toLowerCase().contains(search.toLowerCase())) {
                result.add(b);
            }
        }
        return result;
    }




}