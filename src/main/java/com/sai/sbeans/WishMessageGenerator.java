package com.sai.sbeans;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("wmg")
@Scope("singleton")
public class WishMessageGenerator 
{
	@Autowired
	@Qualifier("lDate1")
	private LocalDate ldate;
	
	public WishMessageGenerator()
	{
		System.out.println("WishMessageGenerator.WishMessageGenerator():: 0 - param constructor");
	}
	public String getDayInAnYear(String user)
	{
		int day = ldate.getDayOfYear();
		if(day==0)
			return 0+"";
		else
			return 365-day+" remaining days in an year  ";
	}

}
