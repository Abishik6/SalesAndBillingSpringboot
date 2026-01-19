package springboot.springcustomer.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Items {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	int item_id;
	String item_name;
	String manu_date;
	String exp_date;
	int tax;
	int discount;
	int price;
	public Items(int item_id, String item_name, String manu_date, String exp_date, int tax, int discount, int price) {
		super();
		this.item_id = item_id;
		this.item_name = item_name;
		this.manu_date = manu_date;
		this.exp_date = exp_date;
		this.tax = tax;
		this.discount = discount;
		this.price = price;
	}
	public Items(String item_name, String manu_date, String exp_date, int tax, int discount, int price) {
		super();
		this.item_name = item_name;
		this.manu_date = manu_date;
		this.exp_date = exp_date;
		this.tax = tax;
		this.discount = discount;
		this.price = price;
	}
	public int getItem_id() {
		return item_id;
	}
	public void setItem_id(int item_id) {
		this.item_id = item_id;
	}
	public String getItem_name() {
		return item_name;
	}
	public void setItem_name(String item_name) {
		this.item_name = item_name;
	}
	public String getManu_date() {
		return manu_date;
	}
	public void setManu_date(String manu_date) {
		this.manu_date = manu_date;
	}
	public String getExp_date() {
		return exp_date;
	}
	public void setExp_date(String exp_date) {
		this.exp_date = exp_date;
	}
	public int getTax() {
		return tax;
	}
	public void setTax(int tax) {
		this.tax = tax;
	}
	public int getDiscount() {
		return discount;
	}
	public void setDiscount(int discount) {
		this.discount = discount;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public Items() {
		super();
	}
	@Override
	public String toString() {
		return "Items [item_id=" + item_id + ", item_name=" + item_name + ", manu_date=" + manu_date + ", exp_date="
				+ exp_date + ", tax=" + tax + ", discount=" + discount + ", price=" + price + "]";
	}
	
	
}
