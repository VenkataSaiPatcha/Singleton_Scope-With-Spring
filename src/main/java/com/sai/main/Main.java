package com.sai.main;

import java.time.LocalDate;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.sai.config.AppConfig;
import com.sai.sbeans.WishMessageGenerator;

public class Main 
{
	public static void main(String[] args) 
	{
		AnnotationConfigApplicationContext ctx = 
				new AnnotationConfigApplicationContext(AppConfig.class);
		WishMessageGenerator m1= ctx.getBean("wmg",WishMessageGenerator.class);
		WishMessageGenerator m2= ctx.getBean("wmg",WishMessageGenerator.class);
		WishMessageGenerator m3= ctx.getBean("wmg",WishMessageGenerator.class);
		WishMessageGenerator m4= ctx.getBean("wmg",WishMessageGenerator.class);
		
		System.out.println("m1 ::"+m1.hashCode()+"m2 ::"+m2.hashCode()+" m3 ::"+m3.hashCode()+" m4 ::"+m4.hashCode());
		
		System.out.println("m1==m2 : ?"+(m1==m2));
		System.out.println("m2==m3 : ?"+(m2==m3));
		System.out.println("m3==m4 : ?"+(m3==m4));
		System.out.println("m4==m1 : ?"+(m4==m1));
		
		System.out.println("--------------------------");
		
		LocalDate l1 = ctx.getBean("lDate1",LocalDate.class);
		LocalDate l2 = ctx.getBean("lDate2",LocalDate.class);
		System.out.println(l1.hashCode()+" -----"+l2.hashCode());
		
		System.out.println();
		
		ctx.close();
	}

}
