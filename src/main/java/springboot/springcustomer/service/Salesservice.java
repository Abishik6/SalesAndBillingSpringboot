package springboot.springcustomer.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import springboot.springcustomer.model.Customer;
import springboot.springcustomer.model.Items;
import springboot.springcustomer.model.Sales;
import springboot.springcustomer.reposiroty.Customerrepository;
import springboot.springcustomer.reposiroty.Itemsrepo;
import springboot.springcustomer.reposiroty.Salesrepo;
@Service
public class Salesservice {
	 @Autowired
	 public Customerrepository crepo;
	 @Autowired
	 public Itemsrepo irepo;
	 @Autowired
	 public Salesrepo srepo;
	
	public int calculateTotal(Items item) {
        int total=item.getPrice()+item.getTax()-item.getDiscount();
        return total;
    }
	
	public List<Customer> select() {
		return crepo.findAll();
		
	}
	public List<Items> select1() {
		  return irepo.findAll();
		
	}
	public Customer cusid(int cuid) {
		return crepo.findById(cuid).orElse(null);
	}
	public Items itemid(int itid) {
		return irepo.findById(itid).orElse(null);
	}
	public Sales save(Sales s) {
	   Sales save = srepo.save(s);
	return save;
	}
	public List<Sales> select2() {
		  return srepo.findAll();
		
	}
}

