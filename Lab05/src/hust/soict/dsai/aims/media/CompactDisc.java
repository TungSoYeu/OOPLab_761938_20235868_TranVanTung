package hust.soict.dsai.aims.media;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import hust.soict.dsai.aims.exception.PlayerException;

public class CompactDisc extends Disc implements Playable {
    private String artist;
    private ArrayList<Track> tracks = new ArrayList<Track>();

    public CompactDisc(String title, String category, String director, String artist, float cost) {
        super(title, category, director, 0, cost);
        this.artist = artist;
    }

    public String getArtist() {
        return artist;
    }

    public boolean addTrack(Track track) {
        if (tracks.contains(track)) {
            System.out.println("The track is already in the CD: " + track.getTitle());
            return false;
        }
        tracks.add(track);
        System.out.println("The track has been added: " + track.getTitle());
        return true;
    }

    public boolean removeTrack(Track track) {
        if (!tracks.contains(track)) {
            System.out.println("The track is not in the CD: " + track.getTitle());
            return false;
        }
        tracks.remove(track);
        System.out.println("The track has been removed: " + track.getTitle());
        return true;
    }

    public List<Track> getTracks() {
        return Collections.unmodifiableList(tracks);
    }

    @Override
    public int getLength() {
        int total = 0;
        for (Track track : tracks) {
            total += track.getLength();
        }
        return total;
    }

    @Override
    public void play() throws PlayerException {
        if (getLength() <= 0) {
            String message = "ERROR: CD length is non-positive for " + getTitle() + ".";
            System.err.println(message);
            throw new PlayerException(message);
        }
        System.out.println("Playing CD: " + getTitle());
        System.out.println("CD length: " + getLength());
        for (Track track : tracks) {
            try {
                track.play();
            } catch (PlayerException exception) {
                String message = "ERROR: A track in CD \"" + getTitle() + "\" cannot be played.";
                System.err.println(message);
                throw new PlayerException(message, exception);
            }
        }
    }

    @Override
    public String toString() {
        return String.format("CD - ID: %d - %s - %s - Artist: %s - Director: %s - %d min - %.2f $ - Tracks: %s",
                getId(), getTitle(), getCategory(), artist, getDirector(), getLength(), getCost(), tracks);
    }
}
