package springboot.springcustomer.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
@Entity
public class Sales {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	int sale_id;
	int total;
	LocalDate date;
	@ManyToOne
	public Customer customer;
	@ManyToOne
	public Items item;
	public Sales(int sale_id, int total, LocalDate date, Customer customer, Items item) {
		super();
		this.sale_id = sale_id;
		this.total = total;
		this.date = date;
		this.customer = customer;
		this.item = item;
	}
	public Sales(int total, LocalDate date, Customer customer, Items item) {
		super();
		this.total = total;
		this.date = date;
		this.customer = customer;
		this.item = item;
	}
	
	public int getSale_id() {
		return sale_id;
	}
	public void setSale_id(int sale_id) {
		this.sale_id = sale_id;
	}
	public int getTotal() {
		return total;
	}
	public void setTotal(int total) {
		this.total = total;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public Customer getCustomer() {
		return customer;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	public Items getItem() {
		return item;
	}
	public void setItem(Items item) {
		this.item = item;
	}
	public Sales() {
		super();
	}
	@Override
	public String toString() {
		return "Sales [sale_id=" + sale_id + ", total=" + total + ", date=" + date + ", customer=" + customer
				+ ", item=" + item + "]";
	}
	
	
	
}
