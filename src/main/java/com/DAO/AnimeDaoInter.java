package com.DAO;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.Entity.Anime;

@Repository
public interface AnimeDaoInter {
	Anime save(Anime a);
	List<Anime> fetchAll();
	Anime fetchById(Integer id);
	List<Anime> customFilter(Anime a);
}
