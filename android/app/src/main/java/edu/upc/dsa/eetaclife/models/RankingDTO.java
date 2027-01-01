package edu.upc.dsa.eetaclife.models;

public class RankingDTO {
    private int rank;
    private String username;
    private int ects;
    private int coins;
    private boolean graduated;
    private String graduationDate;

    public int getRank() { return rank; }
    public String getUsername() { return username; }
    public int getEcts() { return ects; }
    public int getCoins() { return coins; }
    public boolean isGraduated() { return graduated; }
    public String getGraduationDate() { return graduationDate; }
}