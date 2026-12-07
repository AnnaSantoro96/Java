package Project.MediaManagement;

import Project.Store.Type;

import java.util.ArrayList;

public class Store {
    private ArrayList<Media> medias;

    public Store(){
        medias = new ArrayList<>();
    }

    public void addMedia(Media media){
      if(media != null){
          medias.add(media);
      }else {
          throw new IllegalArgumentException("Invalid media input");
      }
    }

    public void printAll() throws NoMediaAvailabelException {
        if(medias.isEmpty()){
            throw new NoMediaAvailabelException("No media availabe");
        }else {
            for (Media media : medias){
                IO.println(media);
            }
        }
    }

    public void deleteMedia(String id){
        boolean found = false;

        for(int i = 0; i < medias.size(); i++){
            if(medias.get(i).getId().equalsIgnoreCase(id)){
                medias.remove(i);
                found = true;
                break;
            }
        }

        if(!found){
            IO.println("Media not found");
        }else{
            IO.println("Media removed");
        }
    }

    public Media searchMedia(String id){
        for (Media media : medias){
            if(media.getId().equalsIgnoreCase(id))
                return media;
        }
        return null;
    }

    public int countMediaByType(Type type){
        int count = 0;

        for(Media media : medias){
            if(media.getType() == type){
                count++;
            }
        }
        return count;
    }
}
