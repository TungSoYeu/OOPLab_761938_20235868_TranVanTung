package hust.soict.dsai.aims.media;

import java.util.Comparator;

public class MediaComparatorByCostTitle implements Comparator<Media> {
    @Override
    public int compare(Media first, Media second) {
        int costCompare = Float.compare(second.getCost(), first.getCost());
        if (costCompare != 0) {
            return costCompare;
        }
        return first.getTitle().compareToIgnoreCase(second.getTitle());
    }
}
