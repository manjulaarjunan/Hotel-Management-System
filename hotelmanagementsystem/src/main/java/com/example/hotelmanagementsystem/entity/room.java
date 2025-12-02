package com.example.hotelmanagementsystem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "hotel")

public class room {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long roomid;

	private String roomtype;
	private double price;

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	private boolean available;

	public room() {

	}

	@Override
	public String toString() {
		return "room [roomid=" + roomid + ", roomtype=" + roomtype + ",  available=" + available + "]";
	}

	public room(long roomid, String roomtype, boolean available) {
		this.roomid = roomid;
		this.roomtype = roomtype;

		this.available = available;

	}

	public boolean isAvailable() {
		return available;
	}

	public void setAvailable(boolean available) {
		this.available = available;
	}

	public long getRoomId() {
		return roomid;
	}

	public void setId(long roomid) {
		this.roomid = roomid;
	}

	public String getRoomtype() {
		return roomtype;
	}

	public void setRoomtype(String roomtype) {
		this.roomtype = roomtype;
	}

}
