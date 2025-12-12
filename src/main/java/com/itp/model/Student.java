package com.itp.model;

public class Student {
	private int rno;
	private String sname;
	private String course;
	private double per;
	public int getRno() {
		return rno;
	}
	public void setRno(int rno) {
		this.rno = rno;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public double getPer() {
		return per;
	}
	public void setPer(double per) {
		this.per = per;
	}
	
	public Student(){}
	public Student(int rno, String sname, String course, double per) {
	
		this.rno = rno;
		this.sname = sname;
		this.course = course;
		this.per = per;
	}
	

}
