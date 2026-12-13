package com.sys.kaigi.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.sys.kaigi.entity.Reservation;
import com.sys.kaigi.model.MeetingRoom;
import com.sys.kaigi.model.ReservationForm;
import com.sys.kaigi.service.MeetingRoomService;
import com.sys.kaigi.service.ReservationService;

@Controller
public class ReservationController { 

    private final ReservationService reservationService;
    private final MeetingRoomService meetingRoomService;

    public ReservationController(ReservationService reservationService,
                                 MeetingRoomService meetingRoomService) {
        this.reservationService = reservationService;
        this.meetingRoomService = meetingRoomService;
    }

    //予約登録画面
    @GetMapping("/reservations/new")
    public String showForm(Model model) {
        model.addAttribute("reservationForm", new ReservationForm());
        model.addAttribute("rooms", meetingRoomService.getRooms());
        return "reservation_form";
    }

    //予約登録処理
    @PostMapping("/reservations")
    public String createReservation(ReservationForm form, Model model) {
    	
    	//フォームの会議室IDから会議室を取得
        MeetingRoom room = meetingRoomService.findById(form.getRoomId());

        //会議室IDが未選択またはない場合
        if (room == null) {
            model.addAttribute("error", "会議室を選択してください");
            model.addAttribute("reservationForm", form);
            model.addAttribute("rooms", meetingRoomService.getRooms());
            return "reservation_form";
        }
        
        //会議室名が入力されていない場合
        if (form.getMeetingTitle() == null || form.getMeetingTitle().isBlank()) {
            model.addAttribute("error", "会議名を入力してください");
            model.addAttribute("reservationForm", form);
            model.addAttribute("rooms", meetingRoomService.getRooms());
            return "reservation_form";
        }

        
     //予約時間が30分刻みかチェック
        if (form.getReservedTime() != null) {
            int minutes = form.getReservedTime().getMinute();
            
            //分が 0 または 30 以外ならエラー
            if (minutes != 0 && minutes != 30) {
                model.addAttribute("error", "予約時間は30分刻みで入力してください");
                model.addAttribute("reservationForm", form);
                model.addAttribute("rooms", meetingRoomService.getRooms());
                return "reservation_form";
            }
        }

        //重複していたらフォームに戻す
        if (reservationService.isDuplicate(
                form.getRoomId(),
                form.getReservedDate(),
                form.getReservedTime())) {

            model.addAttribute("error", "すでに予約されています");
            model.addAttribute("reservationForm", form);
            model.addAttribute("rooms", meetingRoomService.getRooms());
            return "reservation_form";
        }

        //重複していなければ保存
        Reservation r = new Reservation();
        r.setMeetingRoom(room); 
        r.setReservedBy(form.getReservedBy());
        r.setReservedDate(form.getReservedDate());
        r.setReservedTime(form.getReservedTime());
        r.setMeetingTitle(form.getMeetingTitle().trim());


        reservationService.save(r);

        return "redirect:/reservations";
    }

    //予約一覧画面
    @GetMapping("/reservations")
    public String showAll(Model model) {
        model.addAttribute("reservations", reservationService.findAll());
        return "reservation_list";
    }

    //編集画面表示
    @GetMapping("/reservations/edit/{id}")
    public String editReservation(@PathVariable Integer id, Model model) {

        Reservation reservation = reservationService.findById(id);
        
        if (reservation == null) {
            return "redirect:/reservations";
        }

        //Entityから画面用フォームに値を移す
        ReservationForm form = new ReservationForm();
        form.setRoomId(reservation.getMeetingRoom().getId());
        form.setReservedBy(reservation.getReservedBy());
        form.setReservedDate(reservation.getReservedDate());
        form.setReservedTime(reservation.getReservedTime());
        form.setMeetingTitle(reservation.getMeetingTitle());

        
        model.addAttribute("reservation", reservation);
        model.addAttribute("reservationForm", form);
        model.addAttribute("rooms", meetingRoomService.getRooms());

        return "reservation_edit";
    }
    //削除処理 postにするべき
    @PostMapping("/reservations/delete/{id}")
    public String deleteReservation(@PathVariable Integer id) {
        reservationService.deleteById(id);
        return "redirect:/reservations";
    }

    //更新処理 
    @PostMapping("/reservations/update/{id}")
    public String updateReservation(@PathVariable Integer id, ReservationForm form, Model model) {

    	Reservation reservation = reservationService.findById(id);
        if (reservation == null) {
            return "redirect:/reservations";
        }
        //フォームの会議室IDから会議室を取得
        MeetingRoom room = meetingRoomService.findById(form.getRoomId());

        // 会議室IDが未選択またはない場合
        if (room == null) {
            model.addAttribute("error", "会議室を選択してください");
            model.addAttribute("reservation", reservation);
            model.addAttribute("reservationForm", form);
            model.addAttribute("rooms", meetingRoomService.getRooms());
            return "reservation_edit";
        }

    	
    	
    	//会議名が入力されていない場合にエラーを表示する
        if (form.getMeetingTitle() == null || form.getMeetingTitle().isBlank()) {
            //編集画面で予約IDと入力内容を保持して戻す
            model.addAttribute("error", "会議名を入力してください");
            model.addAttribute("reservation", reservation);
            model.addAttribute("reservationForm", form);
            model.addAttribute("rooms", meetingRoomService.getRooms());
            return "reservation_edit";
        }
    	
        Reservation r = reservationService.findById(id);

        r.setMeetingRoom(room);
        r.setReservedBy(form.getReservedBy());
        r.setReservedDate(form.getReservedDate());
        r.setReservedTime(form.getReservedTime());
        //前後にある空白を削除する
        r.setMeetingTitle(form.getMeetingTitle().trim());


        reservationService.save(r);

        return "redirect:/reservations";
    }
}
