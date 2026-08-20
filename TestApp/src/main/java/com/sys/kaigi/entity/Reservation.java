package com.sys.kaigi.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "reservations")
public class Reservation {

    @Id
    private int id;

    private String roomName;
    private String reservedBy;
    private String reservedDate;
    private String reservedTime;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getRoomName() { return roomName; }
    public void setRoomName(String roomName) { this.roomName = roomName; }

    public String getReservedBy() { return reservedBy; }
    public void setReservedBy(String reservedBy) { this.reservedBy = reservedBy; }

    public String getReservedDate() { return reservedDate; }
    public void setReservedDate(String reservedDate) { this.reservedDate = reservedDate; }
    
    public String getReservedTime() { return reservedTime; }
    public void setReservedTime(String reservedTime) { this.reservedTime = reservedTime; }
}
