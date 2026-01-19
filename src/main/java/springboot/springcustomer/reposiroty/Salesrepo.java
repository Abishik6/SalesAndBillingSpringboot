package springboot.springcustomer.reposiroty;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import springboot.springcustomer.model.Sales;
@Repository
public interface Salesrepo extends JpaRepository<Sales, Integer>{

}
