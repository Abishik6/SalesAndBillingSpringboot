package springboot.springcustomer.reposiroty;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import springboot.springcustomer.model.Customer;
@Repository
public interface Customerrepository extends JpaRepository<Customer, Integer>{

}
