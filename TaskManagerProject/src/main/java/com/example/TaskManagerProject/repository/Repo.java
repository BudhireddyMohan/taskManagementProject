package com.example.TaskManagerProject.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.TaskManagerProject.model.Taskmanager;


public interface Repo extends JpaRepository<Taskmanager,Long>{
     List<Taskmanager> findByStatus(String status);
}
