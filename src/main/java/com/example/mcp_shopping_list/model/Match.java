package com.example.mcp_shopping_list.model;

public class Match {

    private String team1;
    private String team2;
    private String date;

    // ✅ Constructor (VERY IMPORTANT)
    public Match(String team1, String team2, String date) {
        this.team1 = team1;
        this.team2 = team2;
        this.date = date;
    }

    // ✅ Default constructor (required for JSON serialization)
    public Match() {
    }

    // ✅ Getters
    public String getTeam1() {
        return team1;
    }

    public String getTeam2() {
        return team2;
    }

    public String getDate() {
        return date;
    }

    // ✅ Setters
    public void setTeam1(String team1) {
        this.team1 = team1;
    }

    public void setTeam2(String team2) {
        this.team2 = team2;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
