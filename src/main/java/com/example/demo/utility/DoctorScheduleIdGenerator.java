package com.example.demo.utility;

import org.springframework.stereotype.Component;

@Component
public class DoctorScheduleIdGenerator 
{
		
	public String nextId(String lastId)
	{
		if(lastId==null || lastId.isBlank())
		{
			return "SCH000001";
		}
		
		String number = lastId.substring(3);
		
		int n= Integer.parseInt(number);	
		n++;
		return String.format("SCH%06d", n);	
	}
	
	

}
