package com.sys.kaigi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sys.kaigi.entity.Reservation;
import com.sys.kaigi.repository.ReservationRepository;

@Service
public class ReservationService {

    private final ReservationRepository repository;

    public ReservationService(ReservationRepository repository) {
        this.repository = repository;
    }

    //一覧取得
    public List<Reservation> findAll() {
        return repository.findAll();
    }

    //予約登録
    public Reservation save(Reservation reservation) {
        return repository.save(reservation);
    }
    //予約データの取得
    public Reservation findById(Integer id) {
        return repository.findById(id).orElse(null);
    }
    //予約削除
    public void deleteById(Integer id) {
        repository.deleteById(id);
    }

    //重複チェック
    public boolean isDuplicate(String roomName, String date, String time) {

        List<Reservation> list =
                repository.findByRoomNameAndReservedDateAndReservedTime(
                        roomName,
                        date,
                        time);
        //重複を検知
        return !list.isEmpty();
    }
}
