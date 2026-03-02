package oneTOoneMaping;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Adhar {
	@Id
	private int id;
	private String Location;
	
	public Adhar() {
		
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getLocation() {
		return Location;
	}
	public void setLocation(String location) {
		Location = location;
	}

}
