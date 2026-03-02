package EmbbededUsage;

import jakarta.persistence.Embeddable;

@Embeddable
public class StudentId {
	
	private Long phno;
	private String email;
	
	public StudentId(Long phno,String email){
		this.phno = phno;
		this.email = email;
		
	}

	public Long getPhno() {
		return phno;
	}

	public void setPhno(Long phno) {
		this.phno = phno;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

}
