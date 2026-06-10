package model;

import java.util.List;

public class ParkingFloor {
    private int floorId;
    private List<ParkingSpot> spotList = null;

    public ParkingFloor(int id) {
        this.floorId = id;
    }

    public int getFloorId() {
        return floorId;
    }

    public void setFloorId(int floorId) {
        this.floorId = floorId;
    }

    public List<ParkingSpot> getSpotList() {
        return spotList;
    }

    public void setSpotList(List<ParkingSpot> spotList) {
        this.spotList = spotList;
    }
}
