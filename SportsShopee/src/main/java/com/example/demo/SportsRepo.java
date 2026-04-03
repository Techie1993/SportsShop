package com.example.demo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SportsRepo extends JpaRepository<SportsItem,Integer> {
	
	List<SportsItem> findByItemname(String itemname);
	List<SportsItem>findByQuantGreaterThan(int quant);
	List<SportsItem> findByActiveSwitch(String activeSwitch);
	

	
}
