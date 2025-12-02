package com.example.hotelmanagementsystem.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.hotelmanagementsystem.entity.room;
import com.example.hotelmanagementsystem.service.roomservice;

@RestController
@RequestMapping("/hotel")
public class roomcontroller {
	private final roomservice s;

	public roomcontroller(roomservice s) {
				this.s = s;
	}
	@PostMapping("/addroom")
	public room addroom(@RequestBody room a)
	{
		return s.addroom(a);
	}
	@GetMapping("/getallroom")
	public List<room> getallroom()
	{
		return s.getallroom();
	}
	@PutMapping("/updateroom/{id}")
	public room updateroom(@PathVariable long id,@RequestBody room a)
	{
		return s.updateroom(id, a);
	}
	@GetMapping("/getroomid/{id}")
	public room getroomid(@PathVariable long id)
	{
		return s.getroomid(id);
	}
	@DeleteMapping("/deleteall")
	public String deleteallroom()
	{
		return "your room has been deleted";
	}
	

}

