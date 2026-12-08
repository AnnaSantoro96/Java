package Project.MediaManagement;

import Project.MediaManagement.Enum.Type;

public class CD extends Media{

    public CD(String id, String artist, String title, String genre, String year, Type type){
        super(id, artist, title, genre, year, type);
    }

    @Override
    public void display() {
        IO.println("ID: " + getId() + "\nArtist: " + getArtist() + "\nTitle: " + getTitle() + "\nGenre: " + getGenre() + "\nYear: " + getYear() + "\nType: " + getType());
    }
}
