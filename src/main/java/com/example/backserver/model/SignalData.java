package com.example.backserver.model;

import java.util.List;
import java.util.Map;

public class SignalData {
    private List<Map<String, String>> mainCell;
    private List<Map<String, Object>> lteNeighbors;
    private List<Map<String, Object>> nrNeighbors;

    public List<Map<String, String>> getMainCell() {
        return mainCell;
    }
    public void setMainCell(List<Map<String, String>> mainCell) {
        this.mainCell = mainCell;
    }
    public List<Map<String, Object>> getLteNeighbors() {
        return lteNeighbors;
    }
    public void setLteNeighbors(List<Map<String, Object>> lteNeighbors) {
        this.lteNeighbors = lteNeighbors;
    }
    public List<Map<String, Object>> getNrNeighbors() {
        return nrNeighbors;
    }
    public void setNrNeighbors(List<Map<String, Object>> nrNeighbors) {
        this.nrNeighbors = nrNeighbors;
    }
}
