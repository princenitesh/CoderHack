package com.crio.coderhack.dto;

public class ScoreUpdateRequest {
    private int score;

    public ScoreUpdateRequest() {}

    public ScoreUpdateRequest(int score) {
        this.score = score;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}
