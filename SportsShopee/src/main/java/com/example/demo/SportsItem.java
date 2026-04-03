package com.example.demo;

import java.time.LocalDate;
import java.util.Scanner;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.stereotype.Component;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Component
@Entity
@Table(name="Sports")
public class SportsItem {

	@Id
	@Column(name="sid")
	private int sid;
	
	@Column(name="itemname")
	private String itemname;
	
	@Column(name="quant")
	private int quant;
	
	@Column(name="price")
	private int price;
	
	@CreationTimestamp
	@Column(name="createDate")
	private LocalDate createDate;
	
	@CreationTimestamp
	@Column(name="updateDate")
	private LocalDate updateDate;
	
	@Column(name="activeSwitch")
	private String activeSwitch;

	public LocalDate getCreateDate() {
		return createDate;
	}
	
	public SportsItem(int sid, String itemname, int quant, int price,String activeSwitch) {
		super();
		this.sid = sid;
		this.itemname = itemname;
		this.quant = quant;
		this.price = price;
		this.activeSwitch = activeSwitch;
	}
	
	public void setCreateDate(LocalDate createDate) {
		this.createDate = createDate;
	}

	public LocalDate getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(LocalDate updateDate) {
		this.updateDate = updateDate;
	}

	public SportsItem() {
		System.out.println("Default..");
	}
	
	public int getSid() {
		return sid;
	}

	public void setSid(int sid) {
		this.sid = sid;
	}

	public String getItemname() {
		return itemname;
	}

	public void setItemname(String itemname) {
		this.itemname = itemname;
	}

	public int getQuant() {
		return quant;
	}

	public void setQuant(int quant) {
		this.quant = quant;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public String getActiveSwitch() {
		return activeSwitch;
	}

	public void setActiveSwitch(String activeSwitch) {
		this.activeSwitch = activeSwitch;
	}

	@Override
	public String toString() {
		return "SportsItem [sid=" + sid + ", itemname=" + itemname + ", quant=" + quant + ", price=" + price
				+ ", createDate=" + createDate + ", updateDate=" + updateDate + ", activeSwitch=" + activeSwitch + "]";
	}	
}
