package model;

public class ParkingSpot {
    private int spotId;
    private ParkingFloor floorId;
    private VechileType vechileType;
    private ParkingStatus parkingStatus;

    public ParkingSpot(int spotId, ParkingFloor floor, VechileType vechileType, ParkingStatus parkingStatus) {
        this.spotId = spotId;
        this.floorId = floor;
        this.vechileType = vechileType;
        this.parkingStatus = parkingStatus;
    }
}
