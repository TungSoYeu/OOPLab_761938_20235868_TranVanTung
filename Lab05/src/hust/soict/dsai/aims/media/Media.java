package hust.soict.dsai.aims.media;

import java.util.Comparator;
import java.util.Objects;

public abstract class Media implements Comparable<Media> {
    public static final Comparator<Media> COMPARE_BY_TITLE_COST = new MediaComparatorByTitleCost();
    public static final Comparator<Media> COMPARE_BY_COST_TITLE = new MediaComparatorByCostTitle();

    private static int nextId = 1;

    private int id;
    private String title;
    private String category;
    private float cost;

    public Media(String title) {
        this(title, null, 0);
    }

    public Media(String title, String category, float cost) {
        this.id = nextId++;
        setTitle(title);
        setCategory(category);
        setCost(cost);
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public float getCost() {
        return cost;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Media title must not be empty.");
        }
        this.title = title;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setCost(float cost) {
        if (cost < 0) {
            throw new IllegalArgumentException("Media cost must be non-negative.");
        }
        this.cost = cost;
    }

    @Override
    public int compareTo(Media other) {
        if (other == null) {
            throw new NullPointerException("Cannot compare a media with null.");
        }
        int titleComparison = compareNullableString(this.title, other.title);
        if (titleComparison != 0) {
            return titleComparison;
        }
        return Float.compare(this.cost, other.cost);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Media)) {
            return false;
        }
        Media other = (Media) obj;
        return Objects.equals(this.title, other.title)
                && Float.compare(this.cost, other.cost) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, cost);
    }

    private static int compareNullableString(String first, String second) {
        if (first == null && second == null) {
            return 0;
        }
        if (first == null) {
            return -1;
        }
        if (second == null) {
            return 1;
        }
        return first.compareTo(second);
    }
}
