package springboot.springcustomer.controller;

import java.time.LocalDate;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


import springboot.springcustomer.model.Customer;
import springboot.springcustomer.model.Items;
import springboot.springcustomer.model.Sales;

import springboot.springcustomer.service.Salesservice;

@Controller
public class salescontroller {
	 @Autowired
	 public Salesservice serv;
	 @GetMapping("/select")
	 public String select(Model model) {
		 model.addAttribute("customers",serv.select());
		 model.addAttribute("items",serv.select1());
		return "select";
	 }
	 @PostMapping("/details")
	    public String details(@RequestParam int cusid,@RequestParam int item_id,Model model) {

	        Customer customer = serv.cusid(cusid);
	        		Items item = serv.itemid(item_id);

	        int total = serv.calculateTotal(item);

	        model.addAttribute("customer", customer);
	        model.addAttribute("item", item);
	        model.addAttribute("total", total);

	        return "details";
	    }

	    @PostMapping("/save")
	    public String save(@RequestParam int cusid, @RequestParam int item_id) {

	        Customer customer = serv.cusid(item_id);
	        Items item = serv.itemid(item_id);

	        Sales sale = new Sales();
	        sale.setCustomer(customer);
	        sale.setItem(item);
	        sale.setTotal(serv.calculateTotal(item));
	        sale.setDate(LocalDate.now());

	        serv.save(sale);
	        return "redirect:/sales";
	    }

	    @GetMapping("/sales")
	    public String list(Model model) {
	        model.addAttribute("sales", serv.select2());
	        return "sales";
	    }
}
