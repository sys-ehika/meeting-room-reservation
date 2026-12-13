package com.sys.kaigi.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import com.sys.kaigi.model.MeetingRoom;

@Entity
@Table(name = "reservations")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    //ルームIDを使って会議室マスタを関連させる
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "room_id", nullable = false)
    private MeetingRoom meetingRoom;
    private String reservedBy;

    @Column(name = "reserved_date")
    private LocalDate reservedDate;
    @Column(name = "Reserved_time")
    private LocalTime reservedTime;
    @Column(name = "meeting_title")
    private String meetingTitle;
    //DBで設定されたタイムスタンプを読み取る
    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
    //DBで設定されたタイムスタンプを読み取る
    @Column(name = "updated_at", insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

   
    public MeetingRoom getMeetingRoom() { return meetingRoom; }
    public void setMeetingRoom(MeetingRoom meetingRoom) { this.meetingRoom = meetingRoom; }
    public String getReservedBy() { return reservedBy; }
    public void setReservedBy(String reservedBy) { this.reservedBy = reservedBy; }
    public LocalDate getReservedDate() { return reservedDate; }
    public void setReservedDate(LocalDate reservedDate) { this.reservedDate = reservedDate; }
    public LocalTime getReservedTime() { return reservedTime; }
    public void setReservedTime(LocalTime reservedTime) { this.reservedTime = reservedTime; }
    public String getMeetingTitle() { return meetingTitle; }
    public void setMeetingTitle(String meetingTitle) { this.meetingTitle = meetingTitle; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}