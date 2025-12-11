package com.main.example.StudentManagement;

import java.util.Objects;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "students")
public class Student {
	
	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column
	private String name;
	
	@Column
	private int marks;
	
	@Column
	private int age;
	
	@Column
	private String password;
	
	public Student() {
		super();
	}
	
	public Student(String name, int marks, int age, String password) {
		super();
		this.name = name;
		this.marks = marks;
		this.age = age;
		this.password = password;
	}
	
	public Student(int id, String name, int marks, int age, String password) {
		super();
		this.id = id;
		this.name = name;
		this.marks = marks;
		this.age = age;
		this.password = password;
	}
	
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
	
	public int getMarks() {
		return marks;
	}
	
	public void setMarks(int marks) {
		this.marks = marks;
	}
	
	public int getAge() {
		return age;
	}
	
	public void setAge(int age) {
		this.age = age;
	}
	
	public String getPassword() {
		return password;
	}
	
	public void setPassword(String password) {
		this.password = password;
	}
	
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", marks=" + marks + ", age=" + age + ", password=" + password + "]";
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(age, id, marks, name, password);
	}
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return age == other.age && id == other.id && marks == other.marks
				&& Objects.equals(name, other.name) && Objects.equals(password, other.password);
	}
}

