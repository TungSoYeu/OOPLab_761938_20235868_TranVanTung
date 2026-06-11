package hust.soict.dsai.aims.media;

import hust.soict.dsai.aims.exception.PlayerException;

public class DigitalVideoDisc extends Disc implements Playable {
    public DigitalVideoDisc(String title) {
        this(title, null, null, 0, 0);
    }

    public DigitalVideoDisc(String title, String category, float cost) {
        this(title, category, null, 0, cost);
    }

    public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
        super(title, category, director, length, cost);
    }

    @Override
    public void play() throws PlayerException {
        if (getLength() <= 0) {
            String message = "ERROR: DVD length is non-positive for " + getTitle() + ".";
            System.err.println(message);
            throw new PlayerException(message);
        }
        System.out.println("Playing DVD: " + getTitle());
        System.out.println("DVD length: " + getLength());
    }

    @Override
    public String toString() {
        return String.format("DVD - ID: %d - %s - %s - %s - %d min - %.2f $",
                getId(), getTitle(), getCategory(), getDirector(), getLength(), getCost());
    }
}
