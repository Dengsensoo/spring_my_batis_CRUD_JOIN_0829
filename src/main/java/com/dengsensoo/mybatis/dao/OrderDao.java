package com.dengsensoo.mybatis.dao;

import java.util.List;

import com.dengsensoo.mybatis.dto.UserOrderDto;

public interface OrderDao {
	
	public List<UserOrderDto> userOrderListDao(String userid); // tider->tv, audio, video
}
