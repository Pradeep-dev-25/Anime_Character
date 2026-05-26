package com.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Entity.Anime;

@Repository
public interface AnimeRepository  extends JpaRepository<Anime, Integer>{

	
}
