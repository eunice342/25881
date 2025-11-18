package id25881.q3;

import java.util.Date;

public class Entity {
    private int id;
    private Date createdDate;
    private Date updatedDate;

    public Entity(int id, Date createdDate, Date updatedDate) {
        if (id <= 0) System.out.println("Error: ID must be > 0 25881");
        this.id = (id > 0) ? id : 1;
        this.createdDate = (createdDate == null) ? new Date() : createdDate;
        this.updatedDate = (updatedDate == null) ? new Date() : updatedDate;
    }

    //  Getters
    public int getId() { return id; }
    public Date getCreatedDate() { return createdDate; }
    public Date getUpdatedDate() { return updatedDate; }
}
