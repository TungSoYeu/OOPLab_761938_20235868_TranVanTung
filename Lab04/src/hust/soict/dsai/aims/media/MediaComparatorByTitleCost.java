package hust.soict.dsai.aims.media;

import java.util.Comparator;

public class MediaComparatorByTitleCost implements Comparator<Media> {
    @Override
    public int compare(Media first, Media second) {
        int titleCompare = first.getTitle().compareToIgnoreCase(second.getTitle());
        if (titleCompare != 0) {
            return titleCompare;
        }
        return Float.compare(second.getCost(), first.getCost());
    }
}
