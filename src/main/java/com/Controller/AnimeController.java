package com.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.AnimeDto.AnimeDto;
import com.DAO.AnimeDaoInter;
import com.Entity.Anime;
import com.Service.AnimeServiceInter;

@RestController
@RequestMapping("/anime")
public class AnimeController {

	@Autowired
	private AnimeServiceInter service;
	

	@PostMapping
	public ResponseStructure save(@RequestBody AnimeDto a) {
		 Anime save = service.save(a);
		 
		 System.out.println("hiiiiii");
		 if(save!=null) {
			 
		 }
		 return null;
	}
	
	@GetMapping
	public List<Anime> fetchAll(){
		return service.fetchAll();
	}
	
	@GetMapping("/")
	public Anime fetchById(@RequestParam Integer id) {
		return service.fetchById(id);
	}
	
	@GetMapping("/custom")
	public List<Anime> customFilter(@RequestBody AnimeDto anime){
		return service.customFilter(anime);
	}
	
	@PostMapping("/reverse")
	public String reverse(@RequestParam String Str) {
//		StringBuilder s=new StringBuilder(Str);
//		return s.reverse().toString();
		
		String s1="";
		for(int i=Str.length()-1;i>=0;i--) {
			s1+=Str.charAt(i);
		}
		return "The Reversed Of "+ Str+ " is ="+s1;
	}
}
