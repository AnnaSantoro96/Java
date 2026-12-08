package Project.MediaManagement;

import Project.MediaManagement.Enum.Type;

public class Vinyl extends Media{
    private String rpmType;

    public Vinyl(String id, String artist, String title, String genre, String year, Type type, String rpmType){
        super(id, artist, title, genre, year, type);
        setRpmType(rpmType);
    }

    public String getRpmType() {
        return rpmType;
    }

    public void setRpmType(String rpmType) {
        if(rpmType == null || rpmType.isBlank()){
            throw new IllegalArgumentException("Invalid rpm");
        }
        this.rpmType = rpmType;
    }

    @Override
    public void display() {
        IO.println("ID: " + getId() + "\nArtist: " + getArtist() + "\nTitle: " + getTitle() + "\nGenre: " + getGenre() + "\nYear: " + getYear() + "\nRpm: " + getRpmType() + "\nType: " + getType());
    }
}
