package com.sys.kaigi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sys.kaigi.model.MeetingRoom;
import com.sys.kaigi.repository.MeetingRoomRepository;

@Service
public class MeetingRoomService {

    private final MeetingRoomRepository repository;

    public MeetingRoomService(MeetingRoomRepository repository) {
        this.repository = repository;
    }

    // 会議室一覧をDBから取得する
    public List<MeetingRoom> getRooms() {
        return repository.findAll();
    }

    // IDから会議室を取得
    public MeetingRoom findById(Integer id) {
        if (id == null) {
            return null;
        }

        return repository.findById(id).orElse(null);
    }
}