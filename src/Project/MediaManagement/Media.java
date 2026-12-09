package Project.MediaManagement;

import Project.MediaManagement.Enum.Type;

public abstract class Media {
    private String id;
    private String artist;
    private String title;
    private String genre;
    private String year;
    private Type type;

    public Media(String id, String artist, String title, String genre, String year, Type type){
        setId(id);
        setArtist(artist);
        setTitle(title);
        setGenre(genre);
        setYear(year);
        setType(type);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if(id == null || id.isBlank()){
            throw new IllegalArgumentException("Invalid id");
        }
        this.id = id;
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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if(title == null || title.isBlank()){
            throw new IllegalArgumentException("Invalid title");
        }
        this.title = title;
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

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        if(type == null){
            throw new IllegalArgumentException("Invalid type");
        }
        this.type = type;
    }

    public abstract void display();
}
