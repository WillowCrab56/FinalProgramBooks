import java.util.ArrayList;
import java.util.List;

/**
 * The Book class. Stores the title, author, id, and keywords of a book.
 *
 * @author Alex Behling 
 * @email abehling@mtu.edu
 *
 * @date 12/14/2026
 */
public class Book {
    private String title;
    private String author;
    private int id;
    private List<String> keywords;

/**
 * Basic constructor, makes a blank book with all of its categories.
 * 
 */

public Book() {
        this.title = "";
        this.author = "";
        this.id = 0;
        this.keywords = new ArrayList<>();
    }


}