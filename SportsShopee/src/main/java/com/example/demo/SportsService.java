package com.example.demo;

import java.util.List;
import java.util.Scanner;
import org.springframework.stereotype.Service;

@Service
public class SportsService {

	private final SportsRepo srepo;

	public SportsService(SportsRepo srepo) {
		super();
		this.srepo = srepo;
	}

	public void Search() {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter sports item to be searched:");
		String spitem = scan.nextLine();

		List<SportsItem> items = srepo.findByItemname(spitem);
		
		if (items.isEmpty()) {
			System.out.println("Not Found!");
		} else {
			System.out.println("Item is available");
			for (SportsItem s : items) {
				System.out.println("Quantity is:" + s.getQuant());
				System.out.println("Price per item is:" + s.getPrice());
				System.out.println("How many items you want:");
				int count=scan.nextInt();
				System.out.println("Amount is:"+s.getPrice() * count);
			}
		}
		 
	}
}
