package com.MovieTicket;

public class Customer {

	private int cId;
	private String cName;
	private int seatNo;

	public Customer(int cId, String cName, int seatno) {
		this.cId = cId;
		this.cName = cName;
		this.seatNo = seatno;
	}

	public int getcId() {
		return cId;
	}

	public void setcId(int cId) {
		this.cId = cId;
	}

	public String getcName() {
		return cName;
	}

	public void setcName(String cName) {
		this.cName = cName;
	}

	public int getSeatNumber() {
		return seatNo;
	}

	public void setSeatNumber(int seatNumber) {
		this.seatNo = seatNumber;
	}

	@Override
	public String toString() {
		return "Customer [cId=" + cId + ", cName=" + cName + ", seatNumber=" + seatNo + ", getcId()=" + getcId()
				+ ", getcName()=" + getcName() + ", getSeatNumber()=" + getSeatNumber() + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}

}
