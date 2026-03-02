package com.lpu;

public interface StudentCRUD {
	
	void saveStudent(Student t);
	void updateStudentName(int id,String name);
	void updateStudentPhone(int id,int phno);
	void deleteStudent(int id);
	void findStudent(int id);
	void finAllStudent(Student s);

}

