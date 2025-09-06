package com.sai.config;

import java.time.LocalDate;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.sai.sbeans")
public class AppConfig
{
	public AppConfig()
	{
		System.out.println("AppConfig.AppConfig() :: 0 - param constructor");
	}
	
	@Bean(name="lDate1")
	public LocalDate setLocalDate()
	{ 
		System.out.println("AppConfig.setLocalDate()");
		return LocalDate.now();
	}
	
	@Bean(name = "lDate2")
	public LocalDate setLocalDate01()
	{
		System.out.println("AppConfig.setLocalDate01()");
		return LocalDate.now();
	}
}
