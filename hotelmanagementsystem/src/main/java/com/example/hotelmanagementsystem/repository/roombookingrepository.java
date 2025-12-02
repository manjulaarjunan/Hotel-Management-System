package com.example.hotelmanagementsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.hotelmanagementsystem.entity.roombooking;

@Repository
public interface roombookingrepository extends JpaRepository<roombooking,Long>{


	

}
