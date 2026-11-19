package com.sys.kaigi.model;

public class ReservationForm {

    private String roomName;
    private String reservedBy;
    private String reservedDate;
    private String reservedTime;
    private String meetingTitle;


    public String getRoomName() { return roomName; }
    public void setRoomName(String roomName) { this.roomName = roomName; }

    public String getReservedBy() { return reservedBy; }
    public void setReservedBy(String reservedBy) { this.reservedBy = reservedBy; }

    public String getReservedDate() { return reservedDate; }
    public void setReservedDate(String reservedDate) { this.reservedDate = reservedDate; }
    
    public String getReservedTime() { return reservedTime; }
    public void setReservedTime(String reservedTime) { this.reservedTime = reservedTime; }

    public String getMeetingTitle() { return meetingTitle; }
    public void setMeetingTitle(String meetingTitle) { this.meetingTitle = meetingTitle; }
}
