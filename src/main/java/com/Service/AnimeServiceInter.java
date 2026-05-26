package com.Service;

import java.util.List;

import com.AnimeDto.AnimeDto;
import com.Entity.Anime;

public interface AnimeServiceInter {

	Anime save(AnimeDto a);
	List<Anime> fetchAll();
	Anime fetchById(Integer id);
	List<Anime> customFilter(AnimeDto a);
}
