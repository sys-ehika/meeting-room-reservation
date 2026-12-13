package com.sys.kaigi.model;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.format.annotation.DateTimeFormat;

public class ReservationForm {

	private Integer roomId;
    private String reservedBy;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate reservedDate;
    @DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
    private LocalTime reservedTime;
    private String meetingTitle;


    public Integer getRoomId() { return roomId; }
    public void setRoomId(Integer roomId) { this.roomId = roomId; }

    public String getReservedBy() { return reservedBy; }
    public void setReservedBy(String reservedBy) { this.reservedBy = reservedBy; }

    public LocalDate getReservedDate() { return reservedDate; }
    public void setReservedDate(LocalDate reservedDate) { this.reservedDate = reservedDate; }
    
    public LocalTime getReservedTime() { return reservedTime; }
    public void setReservedTime(LocalTime reservedTime) { this.reservedTime = reservedTime; }

    public String getMeetingTitle() { return meetingTitle; }
    public void setMeetingTitle(String meetingTitle) { this.meetingTitle = meetingTitle; }
}
