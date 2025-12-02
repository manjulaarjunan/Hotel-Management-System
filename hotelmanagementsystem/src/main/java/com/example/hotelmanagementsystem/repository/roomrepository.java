package com.example.hotelmanagementsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.hotelmanagementsystem.entity.room;

@Repository
public interface roomrepository extends JpaRepository<room,Long> {


}
