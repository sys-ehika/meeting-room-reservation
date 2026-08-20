package com.sys.kaigi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sys.kaigi.model.MeetingRoom;

@Service
public class MeetingRoomService {

    public List<MeetingRoom> getRooms() {
        return List.of(
                new MeetingRoom("Grande"),
                new MeetingRoom("Tall"),
                new MeetingRoom("Short"),
                new MeetingRoom("ラウンジ"),
                new MeetingRoom("フリースペース"),
                new MeetingRoom("ダーツ"),
                new MeetingRoom("区民センター")
                
        );
    }
}
