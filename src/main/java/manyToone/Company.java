package manyToone;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Company {
	
	@Id
	private int compId;
	private String compName;
	private String compLoc;
	
	public Company() {
		
	}
	public int getCompId() {
		return compId;
	}
	public void setCompId(int compId) {
		this.compId = compId;
	}
	public String getCompName() {
		return compName;
	}
	public void setCompName(String compName) {
		this.compName = compName;
	}
	public String getCompLoc() {
		return compLoc;
	}
	public void setCompLoc(String compLoc) {
		this.compLoc = compLoc;
	}
	

}
