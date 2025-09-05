package com.chakri;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Student{
	 private int age;
	 private String name;
	 @Id
	 private int rollno;
	
	@Override
	public String toString() {
		return "Student [age=" + age + ", name=" + name + ", rollno=" + rollno + "]";
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getRollno() {
		return rollno;
	}

	public void setRollno(int rollno) {
		this.rollno = rollno;
	}

	public static void main(String[] args) {
		
		
	}

}
