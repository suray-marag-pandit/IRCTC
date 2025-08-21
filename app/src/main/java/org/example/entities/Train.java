package org.example.entities;

import java.sql.Time;
import java.util.List;
import java.util.Map;

public class Train {
    private String trainId;
    private String trainNo;
    private List<List<Integer>> seats;
    private Map<String, String> stationTiming;
    private List<String> stations;

    // Getters
    public String getTrainId() {
        return trainId;
    }

    public String getTrainNo() {
        return trainNo;
    }

    public List<List<Integer>> getSeats() {
        return seats;
    }

    public Map<String, String> getStationTiming() {
        return stationTiming;
    }

    public List<String> getStations() {
        return stations;
    }

    // Setters
    public void setTrainId(String trainId) {
        this.trainId = trainId;
    }

    public void setTrainNo(String trainNo) {
        this.trainNo = trainNo;
    }

    public void setSeats(List<List<Integer>> seats) {
        this.seats = seats;
    }

    public void setStationTiming(Map<String, String> stationTiming) {
        this.stationTiming = stationTiming;
    }

    public void setStations(List<String> stations) {
        this.stations = stations;
    }

    public  String getTrainInfo(){
        return String.format("Train Id: %s , Train No: %s ",trainId,trainNo);
    }
}