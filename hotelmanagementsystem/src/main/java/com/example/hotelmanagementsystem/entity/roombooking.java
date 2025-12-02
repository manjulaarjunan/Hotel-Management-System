package com.example.hotelmanagementsystem.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "hotelbooking")
public class roombooking {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long roomid;
	@ManyToOne
	private room room;

	public room getRoom() {
		return room;
	}

	public void setRoom(room room) {
		this.room = room;
	}

	private String guestname;
	private LocalDate checkin;
	private LocalDate checkout;

	private double total;

	public roombooking(long roomid, String guestname, LocalDate checkin, LocalDate checkout, double total) {
		this.roomid = roomid;
		this.guestname = guestname;
		this.checkin = checkin;
		this.checkout = checkout;
		this.total = total;

	}

	public roombooking() {

	}

	@Override
	public String toString() {
		return "roombooking [roomid=" + roomid + ", guestname=" + guestname + ", checkin=" + checkin + ", checkout="
				+ checkout + ",  total=" + total + "]";
	}

	public void setTotal(double total) {
		this.total = total;
	}

	public long getRoomId() {
		return roomid;
	}

	public void setId(long id) {
		this.roomid = id;
	}

	public String getGuestname() {
		return guestname;
	}

	public void setGuestname(String guestname) {
		this.guestname = guestname;
	}

	public LocalDate getCheckin() {
		return checkin;
	}

	public void setCheckin(LocalDate checkin) {
		this.checkin = checkin;
	}

	public LocalDate getCheckout() {
		return checkout;
	}

	public void setCheckout(LocalDate checkout) {
		this.checkout = checkout;
	}

}
