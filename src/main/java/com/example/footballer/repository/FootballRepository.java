package com.example.footballer.repository;

import com.example.footballer.entity.Footballer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FootballRepository extends JpaRepository <Footballer,Integer>{

    boolean existsByName(String name);

}
