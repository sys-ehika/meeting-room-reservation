package com.sys.kaigi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sys.kaigi.entity.Reservation;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Integer> {

    //重複をチェック
    List<Reservation> findByRoomNameAndReservedDateAndReservedTime(
            String roomName,
            String reservedDate,
            String reservedTime
    );
}
