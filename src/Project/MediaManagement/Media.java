package Project.MediaManagement;

import Project.Store.Type;

public class Media {
    private String id;
    private Type type;

    public Media(String id, Type type){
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

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        if(type == null){
            throw new IllegalArgumentException("Invalid type");
        }
        this.type = type;
    }

    @Override
    public String toString() {
        return "ID: " + getId() + "\nType: " + getType();
    }
}
