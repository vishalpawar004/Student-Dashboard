package com.itp.model;

public final class Player {
	
	public String name;
	public int Jno;
	public int match;
	
	public Player(){}
	public Player(String name, int jno, int match) {
		this.name = name;
		Jno = jno;
		this.match = match;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getJno() {
		return Jno;
	}
	public void setJno(int jno) {
		Jno = jno;
	}
	public int getMatch() {
		return match;
	}
	public void setMatch(int match) {
		this.match = match;
	}
	@Override
	public String toString() {
		return "player [name=" + name + ", Jno=" + Jno + ", match=" + match + "]";
	}
	
	

}
