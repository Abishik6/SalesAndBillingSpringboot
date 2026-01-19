package springboot.springcustomer.reposiroty;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import springboot.springcustomer.model.Items;
@Repository
public interface Itemsrepo extends JpaRepository<Items, Integer>{

}
