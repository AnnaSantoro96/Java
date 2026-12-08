package Project.MediaManagement;


import Project.MediaManagement.Exception.MediaAlreadyExsistsException;
import Project.MediaManagement.Exception.NoMediaAvailabelException;

import java.util.ArrayList;

public class Store {
private ArrayList<Media> medias;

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

    public void removeMedia(Media media) throws NoMediaAvailabelException {

        if(media == null){
            throw new IllegalArgumentException("Invalid input");
        }

        for(Media m : medias){
            if(!m.getId().equalsIgnoreCase(media.getId())){
                throw new NoMediaAvailabelException("The media in not present");
            }
        }

        medias.remove(media);
    }

    public void printAll() throws NoMediaAvailabelException {
    if(medias.isEmpty()){
        throw new NoMediaAvailabelException("No Media availabel");
    }
    for(Media media : medias){
        media.display();
    }
    }

    public Media foundMidiaById(String id) throws NoMediaAvailabelException {
        if(id == null || id.isBlank()){
            throw new IllegalArgumentException("Invalid input");
        }

        for(Media media : medias){
            if(!media.getId().equalsIgnoreCase(id)){
                throw new NoMediaAvailabelException("The media in not present");
            }else {
                return media;
            }
        }
        return null;
    }

    public Media foundMediaByTitle(String title) throws NoMediaAvailabelException {
        if(title == null || title.isBlank()){
            throw new IllegalArgumentException("Invalid title");
        }

        for(Media media : medias){
            if(!media.getTitle().equalsIgnoreCase(title)){
                throw new NoMediaAvailabelException("The media is not present");
            }else {
                return media;
            }
        }
        return null;
    }
}
