package com.example.patrolapp;

public class Checkpoint {
    private int id;
    private String description;
    private int isDone;
    private String timeCompleted;
    private int order;
    private String userNotes;
    private double latitude;
    private double longitude;





    public Checkpoint(int id, String description, int isDone, String timeCompleted, int order, String userNotes,double latitude, double longitude) {
        this.id = id;
        this.description = description;
        this.isDone = isDone;
        this.timeCompleted = timeCompleted;
        this.order = order;
        this.userNotes = userNotes;
        this.latitude = latitude;
        this.longitude = longitude;

    }


    public String getDescription() {
        return description;
    }

    public int getIsDone() {
        return isDone;
    }

    public String getTimeCompleted() {
        return timeCompleted;
    }

    public int getOrder() {
        return order;
    }
    public String getUserNotes() {
        return userNotes;
    }
    public int getId() {
        return id;
    }

    public void setUserNotes(String userNotes) {
        this.userNotes = userNotes;
    }
    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

}