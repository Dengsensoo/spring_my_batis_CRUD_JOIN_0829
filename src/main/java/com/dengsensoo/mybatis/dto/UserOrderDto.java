package com.dengsensoo.mybatis.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserOrderDto {
	
	private String userid;
	private String username;
	private int orderid;
	
}
