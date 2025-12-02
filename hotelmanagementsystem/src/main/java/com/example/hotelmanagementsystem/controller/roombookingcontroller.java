package com.example.hotelmanagementsystem.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.hotelmanagementsystem.entity.roombooking;
import com.example.hotelmanagementsystem.service.roombookingservice;

@RestController
@RequestMapping("/hotelroom")
public class roombookingcontroller {
	private final roombookingservice s1;

	public roombookingcontroller(roombookingservice s1) {
				this.s1 = s1;
	}
	@PostMapping("/bookingroom/{id}")
	public roombooking  bookingroom(@RequestBody roombooking a, @PathVariable Long id)
	{
		return s1.bookingroom(a, id);
	}
	@PutMapping("/checkout/{roomid}")
	public  String checkout(@PathVariable long roomid)
	{
		return s1.checkout(roomid);
	}
	

}
