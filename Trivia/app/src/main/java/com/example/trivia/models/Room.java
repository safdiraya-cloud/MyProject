package com.example.trivia.models;

import java.util.List;
import java.util.Map;

public class Room {
    private String roomId;
    private String roomCode;
    private String hostUid;
    private String categoryId;
    private String status; // مثلاً: "waiting", "playing", "finished"
    private int currentQuestionIndex;
    private List<String> playerUids;
    private Map<String, Integer> scores;

    // بناء فارغ مطلوب لـ Cloud Firestore
    public Room() {
    }

    // بناء لإنشاء غرفة لعب جماعي جديدة
    public Room(String roomId, String roomCode, String hostUid, String categoryId, String status,
                int currentQuestionIndex, List<String> playerUids, Map<String, Integer> scores) {
        this.roomId = roomId;
        this.roomCode = roomCode;
        this.hostUid = hostUid;
        this.categoryId = categoryId;
        this.status = status;
        this.currentQuestionIndex = currentQuestionIndex;
        this.playerUids = playerUids;
        this.scores = scores;
    }

    public String getRoomId() {
        return roomId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public String getRoomCode() {
        return roomCode;
    }

    public void setRoomCode(String roomCode) {
        this.roomCode = roomCode;
    }

    public String getHostUid() {
        return hostUid;
    }

    public void setHostUid(String hostUid) {
        this.hostUid = hostUid;
    }

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getCurrentQuestionIndex() {
        return currentQuestionIndex;
    }

    public void setCurrentQuestionIndex(int currentQuestionIndex) {
        this.currentQuestionIndex = currentQuestionIndex;
    }

    public List<String> getPlayerUids() {
        return playerUids;
    }

    public void setPlayerUids(List<String> playerUids) {
        this.playerUids = playerUids;
    }

    public Map<String, Integer> getScores() {
        return scores;
    }

    public void setScores(Map<String, Integer> scores) {
        this.scores = scores;
    }
}