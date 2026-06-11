package hust.soict.dsai.aims.media;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Book extends Media {
    private ArrayList<String> authors = new ArrayList<String>();

    public Book(String title, String category, float cost) {
        super(title, category, cost);
    }

    public boolean addAuthor(String authorName) {
        if (authors.contains(authorName)) {
            System.out.println("The author is already in the author list: " + authorName);
            return false;
        }
        authors.add(authorName);
        System.out.println("The author has been added: " + authorName);
        return true;
    }

    public boolean removeAuthor(String authorName) {
        if (!authors.contains(authorName)) {
            System.out.println("The author is not in the author list: " + authorName);
            return false;
        }
        authors.remove(authorName);
        System.out.println("The author has been removed: " + authorName);
        return true;
    }

    public List<String> getAuthors() {
        return Collections.unmodifiableList(authors);
    }

    @Override
    public String toString() {
        return String.format("Book - ID: %d - %s - %s - Authors: %s - %.2f $",
                getId(), getTitle(), getCategory(), authors, getCost());
    }
}
