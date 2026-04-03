package com.example.demo;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

@SpringBootApplication
public class SportsShopeeApplication {

	private final SportsService sportsService;
	private final SportsRepo srepo;
	private final SportsItem sportsItems;

	public SportsShopeeApplication(SportsRepo srepo, SportsItem sportsItems, SportsService sportsService) {
		super();
		this.srepo = srepo;
		this.sportsItems = sportsItems;
		this.sportsService = sportsService;
	}

	public static void main(String[] args) {
		ConfigurableApplicationContext ctx = SpringApplication.run(SportsShopeeApplication.class, args);
		SportsRepo sprtsrepo = ctx.getBean(SportsRepo.class);
		
	

		SportsItem s1 = new SportsItem(6, "Leather Bat", 14, 350, "Y");
		SportsItem s2 = new SportsItem(7, "Cork Ball", 18, 450, "Y");
		SportsItem s3 = new SportsItem(8, "Spikes", 19, 750, "Y");
		SportsItem s4 = new SportsItem(9, "Trekking Shoes", 24, 550, "Y");
		SportsItem s5 = new SportsItem(10, "Chess Board", 14, 750, "Y");

		List<SportsItem> StuData = Arrays.asList(s1, s2, s3, s4, s5);
		sprtsrepo.saveAll(StuData);		
		
		
		
		SportsItem data = sprtsrepo.findById(1).get();
		data.setActiveSwitch("N");
		sprtsrepo.save(data);

		System.out.println("Finding all active records!\n");
		List<SportsItem> SData = sprtsrepo.findByActiveSwitch("Y");
		for(SportsItem s:SData) {
			System.out.println(s.getItemname());
		}

		
		  SportsService service = ctx.getBean(SportsService.class); 
		  service.Search();
		  
		 		
		  	Scanner scan = new Scanner(System.in);
			System.out.println("Enter page number:");
			int pnum = scan.nextInt();
			int pageSize = 3;

			List<SportsItem> AllData = sprtsrepo.findAll();
			PageRequest off = PageRequest.of(pnum - 1, pageSize);
			Page<SportsItem> findAll = sprtsrepo.findAll(off);
			List<SportsItem> content = findAll.getContent();
			content.forEach(System.out::println);

		/*
		 * System.out.println("Sorting Data\n");
		 * List<SportsItem>AllData=sprtsrepo.findAll(Sort.by("createDate").descending())
		 * ; for(SportsItem s:AllData) {
		 * System.out.println(s.getItemname()+"-"+s.getQuant()); }
		 */

	}
}
