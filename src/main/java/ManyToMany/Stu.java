package ManyToMany;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Stu {
	@Id
	private int id;
	private String name;
	private long phno;
	@ManyToMany
	private List<Sub> subjects;
	
	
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


	public long getPhno() {
		return phno;
	}


	public void setPhno(long phno) {
		this.phno = phno;
	}


	public List<Sub> getSubjects() {
		return subjects;
	}


	public void setSubjects(List<Sub> subjects) {
		this.subjects = subjects;
	}


	public Stu(int id, String name, long phno, List<Sub> subjects) {
		super();
		this.id = id;
		this.name = name;
		this.phno = phno;
		this.subjects = subjects;
	}

}
