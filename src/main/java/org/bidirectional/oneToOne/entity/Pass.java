package org.bidirectional.oneToOne.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Pass {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int passportid;
	
	private String PassNumber;
	
	@OneToOne(mappedBy = "pass")
	private Emp emp;

	public int getPassportid() {
		return passportid;
	}

	public void setPassportid(int passportid) {
		this.passportid = passportid;
	}

	public String getPassNumber() {
		return PassNumber;
	}

	public void setPassNumber(String passNumber) {
		PassNumber = passNumber;
	}

	public Emp getEmp() {
		return emp;
	}

	public void setEmp(Emp emp) {
		this.emp = emp;
	}
	
	
}
