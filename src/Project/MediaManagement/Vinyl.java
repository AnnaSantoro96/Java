package Project.MediaManagement;

import Project.Store.Type;

public class Vinyl extends Media{
    private String artist;
    private String genre;
    private String year;
    private String rpmType;

    public Vinyl(String id, Type type, String artist, String genre, String year, String rpmType){
        super(id, type);
        setArtist(artist);
        setGenre(genre);
        setYear(year);
        setRpmType(rpmType);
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

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        if(genre == null || genre.isBlank()){
            throw new IllegalArgumentException("Invalid genre");
        }
        this.genre = genre;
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

    public String getRpmType() {
        return rpmType;
    }

    public void setRpmType(String rpmType) {
        if(rpmType == null || rpmType.isBlank()){
            throw new IllegalArgumentException("Invalid rpmType");
        }
        this.rpmType = rpmType;
    }

    @Override
    public String toString() {
        return super.toString() + "\nArtist: " + getArtist() + "\nGenre: " + getGenre() + "\nYear: " + getYear() + "\nRpm type: " + getRpmType();
    }
}
