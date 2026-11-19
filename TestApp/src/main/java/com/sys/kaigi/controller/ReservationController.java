package com.sys.kaigi.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.sys.kaigi.entity.Reservation;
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
    	
    	//会議室が選択されていない場合
        if (form.getRoomName() == null || form.getRoomName().isEmpty()) {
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
        String time = form.getReservedTime(); 

        if (time != null && !time.isEmpty()) {
            String[] parts = time.split(":");
            int minutes = Integer.parseInt(parts[1]);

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
                form.getRoomName(),
                form.getReservedDate(),
                form.getReservedTime())) {

            model.addAttribute("error", "すでに予約されています");
            model.addAttribute("reservationForm", form);
            model.addAttribute("rooms", meetingRoomService.getRooms());
            return "reservation_form";
        }

        //重複していなければ保存
        Reservation r = new Reservation();
        r.setRoomName(form.getRoomName());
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

        model.addAttribute("reservation", reservation);
        model.addAttribute("rooms", meetingRoomService.getRooms());

        return "reservation_edit";
    }
    //削除処理 postにするべき
    @GetMapping("/reservations/delete/{id}")
    public String deleteReservation(@PathVariable Integer id) {
        reservationService.deleteById(id);
        return "redirect:/reservations";
    }

    //更新処理 
    @PostMapping("/reservations/update/{id}")
    public String updateReservation(@PathVariable Integer id, Reservation form) {

        Reservation r = reservationService.findById(id);

        r.setRoomName(form.getRoomName());
        r.setReservedBy(form.getReservedBy());
        r.setReservedDate(form.getReservedDate());
        r.setReservedTime(form.getReservedTime());
        r.setMeetingTitle(form.getMeetingTitle());


        reservationService.save(r);

        return "redirect:/reservations";
    }
}
