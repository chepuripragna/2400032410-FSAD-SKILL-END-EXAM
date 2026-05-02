package com.klu.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "restaurant")
public class Restaurant 
{
    @Id
    @Column(nullable = false)
    private int rid;   

    private String name;

    @Temporal(TemporalType.DATE)
    private Date date;

    private String status;

    public int getRid() { return rid; }
    public void setRid(int rid) { this.rid = rid; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}