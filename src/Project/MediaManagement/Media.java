package Project.MediaManagement;

public class Media {
    private String id;
    private String type;

    public Media(String id, String type){
        setId(id);
        setType(type);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if(id == null || id.isBlank()){
            throw new IllegalArgumentException("Invalid input");
        }
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        if(type == null || type.isBlank()){
            throw new IllegalArgumentException("Invalid type");
        }
        this.type = type;
    }

    @Override
    public String toString() {
        return "ID: " + getId() + "\nType: " + getType();
    }
}
