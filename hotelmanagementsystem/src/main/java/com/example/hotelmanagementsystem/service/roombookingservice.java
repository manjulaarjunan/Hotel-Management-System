package com.example.hotelmanagementsystem.service;

import java.time.temporal.ChronoUnit;

import org.springframework.stereotype.Service;

import com.example.hotelmanagementsystem.entity.room;
import com.example.hotelmanagementsystem.entity.roombooking;
import com.example.hotelmanagementsystem.repository.roombookingrepository;
import com.example.hotelmanagementsystem.repository.roomrepository;

@Service
public class roombookingservice {
	private final roombookingrepository r1;
	private final roomrepository r2;

	public roombookingservice(roombookingrepository r1, roomrepository r2) {
		this.r1 = r1;
		this.r2 = r2;
	}

	public roombooking bookingroom(roombooking a, Long roomid) {
		room room1 = r2.findById(roomid).orElseThrow();
		if (!room1.isAvailable()) {
			throw new RuntimeException("room is already booked");
		}
		long day = ChronoUnit.DAYS.between(a.getCheckin(), a.getCheckout());
		double total1 = day * (room1.getPrice());
		a.setRoom(room1);
		room1.setAvailable(false);
		a.setTotal(total1);
		r2.save(room1);
		return r1.save(a);
	}

	public String checkout(long roomid) {
		roombooking r3 = r1.findById(roomid).orElseThrow();
		room room1 = r3.getRoom();
		room1.setAvailable(true);
		r2.save(room1);
		return "check out successfully";
	}

}
