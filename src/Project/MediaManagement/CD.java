package Project.MediaManagement;

import Project.Store.Type;

public class CD extends Media{
    private String artist;
    private String genre;
    private String year;

    public CD(String id, Type type, String artist, String genre, String year){
        super(id, type);
        setArtist(artist);
        setGenre(genre);
        setYear(year);

    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        if(genre == null || genre.isBlank()){
            throw new IllegalArgumentException("Invalid genre");
        }
        this.genre = genre;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        if(artist == null || artist.isBlank()){
            throw new IllegalArgumentException("Invalid artist");
        }
        this.artist = artist;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        if(year == null || year.isBlank()){
            throw new IllegalArgumentException("Invalid year");
        }
        this.year = year;
    }

    @Override
    public String toString() {
        return super.toString() + "\nArtist: " + getArtist() + "\nGenre: " + getGenre() + "\nYear: " + getYear();
    }
}
