package Payload;

import java.util.List;

public class PetPayload {

    private int id;
    private CategoryPojo category;
    private String name;
    private List<String> photoUrls;
    private List<TagsPojo> tags;
    private String status;

    public PetPayload(int id, CategoryPojo category,String name, List<String> photoUrls,List<TagsPojo> tags,String status)
    {
        this.id = id;
        this.category = category;
        this.name = name;
        this.photoUrls = photoUrls;
        this.tags = tags;
        this.status = status;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public CategoryPojo getCategory() {
        return category;
    }

    public void setCategory(CategoryPojo category) {
        this.category = category;
    }

    public List<String> getPhotoUrls() {
        return photoUrls;
    }

    public void setPhotoUrls(List<String> photoUrls) {
        this.photoUrls = photoUrls;
    }

    public List<TagsPojo> getTags() {
        return tags;
    }

    public void setTags(List<TagsPojo> tags) {
        this.tags = tags;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}


