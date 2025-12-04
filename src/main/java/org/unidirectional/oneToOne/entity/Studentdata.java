package org.unidirectional.oneToOne.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Studentdata {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private String name;
	
	private String city;
	
	@OneToOne(cascade = CascadeType.ALL)
	private DocumentS doc;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public DocumentS getDoc() {
		return doc;
	}

	public void setDoc(DocumentS doc) {
		this.doc = doc;
	}

	@Override
	public String toString() {
		return "Studentdata [id=" + id + ", name=" + name + ", city=" + city + ", doc=" + doc + "]";
	}
	
	
	
}
