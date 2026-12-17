package edu.upc.dsa.eetaclife.models;

public class Question {
    private String date;
    private String title;
    private String message;
    private String sender;

    public Question(String date, String title, String message, String sender) {
        this.date = date;
        this.title = title;
        this.message = message;
        this.sender = sender;
    }

    public String getDate() { return date; }
    public String getTitle() { return title; }
    public String getMessage() { return message; }
    public String getSender() { return sender; }
}