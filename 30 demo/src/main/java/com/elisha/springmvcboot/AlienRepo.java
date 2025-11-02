package com.elisha.springmvcboot;

import org.springframework.data.jpa.repository.JpaRepository;

import com.elisha.springmvcboot.model.Alien;

public interface AlienRepo extends JpaRepository<Alien, Integer>{

}
