package oneTOoneMapingCAR;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Engine {
	
	@Id
	private int engineID;
	private String engineName;
	
	public Engine() {
		
	}
	public int getEngineID() {
		return engineID;
	}
	public void setEngineID(int engineID) {
		this.engineID = engineID;
	}
	public String getEngineName() {
		return engineName;
	}
	public void setEngineName(String engineName) {
		this.engineName = engineName;
	}

}
