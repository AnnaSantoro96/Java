package Project.MediaManagement;


import Project.MediaManagement.Exception.MediaAlreadyExsistsException;
import Project.MediaManagement.Exception.NoMediaAvailabelException;

import java.util.ArrayList;
import java.util.List;

public class Store {
final List<Media> medias;

public Store(){
    medias = new ArrayList<>();
}

    public void addMedia(Media media) throws MediaAlreadyExsistsException {

        if(media == null){
            throw new IllegalArgumentException("Invalid input");
        }

        for(Media m : medias){
            if(m.getId().equalsIgnoreCase(media.getId())){
                throw new MediaAlreadyExsistsException("The media is already present");
            }
        }

        medias.add(media);
    }


    public void removeMedia(String id) throws NoMediaAvailabelException {
        if(id == null || id.isBlank()){
            throw new IllegalArgumentException("Invalid input");
        }

        for(int i = 0; i < medias.size(); i++){
            if(medias.get(i).getId().equalsIgnoreCase(id)){
                medias.remove(i);
                return;
            }
        }
        throw new NoMediaAvailabelException("No media available");
    }

    public void printAll() throws NoMediaAvailabelException {
    if(medias.isEmpty()){
        throw new NoMediaAvailabelException("No Media availabel");
    }
    for(Media media : medias){
        media.display();
    }
    }


    public ArrayList<Media> findAllMediaById(String id){
        if(id == null || id.isBlank()){
            throw new IllegalArgumentException("Invalid id");
        }

        ArrayList<Media> mediaById = new ArrayList<>();
        for (Media media : medias){
            if(media.getId().equalsIgnoreCase(id)){
                mediaById.add(media);
            }
        }
        return mediaById;
    }

    public ArrayList<Media> findAllMediaByTitle(String title){
        if(title == null || title.isBlank()){
            throw new IllegalArgumentException("Invalid title");
        }

        ArrayList<Media> mediaByTitle = new ArrayList<>();
        for (Media media : medias){
            if(media.getTitle().equalsIgnoreCase(title)){
                mediaByTitle.add(media);
            }
        }
        return mediaByTitle;
    }

    public ArrayList<Media> findAllMediaByArtist(String artist){
        if(artist == null || artist.isBlank()){
            throw new IllegalArgumentException("Invalid artist");
        }

        ArrayList<Media> mediaByArtist = new ArrayList<>();
        for(Media media : medias){
            if(media.getArtist().equalsIgnoreCase(artist)){
                mediaByArtist.add(media);
            }
        }
        return mediaByArtist;
    }

    public void printAllMediaByGener(String gener){
        if(gener == null || gener.isBlank()){
            throw new IllegalArgumentException("Invalid gener");
        }

        for(Media media : medias){
            if(media.getGenre().equalsIgnoreCase(gener)){
                IO.println(media.getGenre());
            }
        }
    }
}
