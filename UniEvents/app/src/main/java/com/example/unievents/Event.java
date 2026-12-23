package com.example.unievents;

public class Event {
    public String id;
    public String title;
    public String date;
    public String venue;
    public String description;
    public int rsvpCount;

    public Event() {} // Required for Firebase Firestore

    public Event(String id, String title, String date, String venue, String description, int rsvpCount) {
        this.id = id;
        this.title = title;
        this.date = date;
        this.venue = venue;
        this.description = description;
        this.rsvpCount = rsvpCount;
    }
}
