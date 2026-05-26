package com.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.AnimeDto.AnimeDto;
import com.DAO.AnimeDao;
import com.DAO.AnimeDaoInter;
import com.Entity.Anime;
import com.Repository.AnimeRepository;

@Service
public class AnimeService implements AnimeServiceInter{

	

	@Autowired
	private AnimeDaoInter dao;
	
	public static Anime convertDto(AnimeDto a) {
		Anime anime=new Anime();
		anime.setId(a.getId());
		anime.setName(a.getName());
		anime.setTitle(a.getTitle());
		anime.setAge(a.getAge());
		anime.setRating(a.getRating());
		
		return anime;
	}
	@Override
	public Anime save(AnimeDto a) {
		return dao.save(convertDto(a));
	}

	@Override
	public List<Anime> fetchAll() {
		return dao.fetchAll();
	}

	@Override
	public Anime fetchById(Integer id) {
		return dao.fetchById(id);
	}

	@Override
	public List<Anime> customFilter(AnimeDto a) {
		return dao.customFilter(convertDto(a));
	}
	
	
}
