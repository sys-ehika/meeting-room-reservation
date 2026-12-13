package com.sys.kaigi.repository;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sys.kaigi.entity.Reservation;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Integer> {

    //重複を日付と時間でチェック
    boolean existsByMeetingRoom_IdAndReservedDateAndReservedTime(
    		Integer roomId,
            LocalDate reservedDate,
            LocalTime reservedTime
    );
}
