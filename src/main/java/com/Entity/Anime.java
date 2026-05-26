package com.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Anime {

	@Id
	private Integer id;
	private String name;
	private Integer age;
	private String title;
	private Double rating;
	public Anime() {
		
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Integer getAge() {
		return age;
	}
	public void setAge(Integer age) {
		this.age = age;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public Double getRating() {
		return rating;
	}
	public void setRating(Double rating) {
		this.rating = rating;
	}
	
	
	
}
