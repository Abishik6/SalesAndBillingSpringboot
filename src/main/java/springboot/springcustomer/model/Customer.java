package springboot.springcustomer.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	int cusid;
	String cusname;
	String address;
	String place;
	public Customer(int cusid, String cusname, String address, String place) {
		super();
		this.cusid = cusid;
		this.cusname = cusname;
		this.address = address;
		this.place = place;
	}
	public Customer(String cusname, String address, String place) {
		super();
		this.cusname = cusname;
		this.address = address;
		this.place = place;
	}
	
	public Customer() {
		super();
	}
	public int getCusid() {
		return cusid;
	}
	public void setCusid(int cusid) {
		this.cusid = cusid;
	}
	public String getCusname() {
		return cusname;
	}
	public void setCusname(String cusname) {
		this.cusname = cusname;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getPlace() {
		return place;
	}
	public void setPlace(String place) {
		this.place = place;
	}
	@Override
	public String toString() {
		return "Customer [cusid=" + cusid + ", cusname=" + cusname + ", address=" + address + ", place=" + place + "]";
	}
	
	
}