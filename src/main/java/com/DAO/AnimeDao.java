package com.DAO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Repository;

import com.Entity.Anime;
import com.Repository.AnimeRepository;

@Repository
public class AnimeDao implements AnimeDaoInter{

	@Autowired
	private AnimeRepository repository;
	@Override
	public Anime save(Anime a) {
		return repository.save(a);
	}

	@Override
	public List<Anime> fetchAll() {
		return repository.findAll();
	}

	@Override
	public Anime fetchById(Integer id) {
		return repository.findById(id).orElseThrow(()-> new RuntimeException("Invalid ID"));
	}

	@Override
	public List<Anime> customFilter(Anime a) {
	Example<Anime> example = Example.of(a);
	return repository.findAll(example);
	}

}
