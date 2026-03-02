package EmbbededUsage;

import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Student2 {
	
	private String name;
	private int age;
	
	@Embedded 
	private Address address;
	
	@ElementCollection  //create table
	private List<String> subject;
	
	@EmbeddedId
	private StudentId studentid;
	
	
	public StudentId getStudentid() {
		return studentid;
	}

	public void setStudentid(StudentId studentid) {
		this.studentid = studentid;
	}

	//getters and setters
	

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	public List<String> getSubject() {
		return subject;
	}

	public void setSubject(List<String> subject) {
		this.subject = subject;
	}

	

}
