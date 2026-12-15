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
public class books {
    private String title;
    private String author;
    private int id;
    private List<String> keywords;

/**
 * Basic constructor, makes a blank book with all of its categories.
 * 
 */

public books() {
        this.title = "";
        this.author = "";
        this.id = 0;
        this.keywords = new ArrayList<>();
    }

public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<String> getKeywords() {
        return new ArrayList<>(keywords);
    }

    public void setKeywords(List<String> keywords) {
        this.keywords = new ArrayList<>(keywords);
    }

    @Override
    public String toString() {
        return id + ": " + title + " by " + author + " " + keywords;
    }
}
