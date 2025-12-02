package com.example.hotelmanagementsystem.service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.example.hotelmanagementsystem.entity.room;
import com.example.hotelmanagementsystem.repository.roomrepository;
@Service
public class roomservice {

	private final roomrepository r;

	public roomservice(roomrepository r) {
		this.r = r;
	}

	public room addroom(room a) {
		a.setAvailable(true);
		return r.save(a);
	}

	public List<room> getallroom() {
		return r.findAll();
	}

	public room updateroom(long roomid, room a) {
		room a1 = r.findById(roomid).orElseThrow();
		a1.setId(a.getRoomId());
		a1.setRoomtype(a.getRoomtype());

		return r.save(a1);
	}

	public room getroomid(long roomid) {
		return r.findById(roomid).orElse(null);
	}
public String deleteallroom() {
		r.deleteAll();
		return "all record deleted";
	}

}
