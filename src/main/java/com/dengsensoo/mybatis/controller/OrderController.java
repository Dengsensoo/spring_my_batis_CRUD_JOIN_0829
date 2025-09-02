package com.dengsensoo.mybatis.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.ibatis.session.SqlSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.dengsensoo.mybatis.dao.OrderDao;
import com.dengsensoo.mybatis.dto.UserOrderDto;

@Controller
public class OrderController {
	
	@Autowired
	private SqlSession sqlSession; //DI(의존성 자동 주입)
	
	@RequestMapping(value = "/orderlist")
	public String orderlist(HttpServletRequest request, Model model) {
		
		OrderDao orderDao = sqlSession.getMapper(OrderDao.class);
		List<UserOrderDto> userOrderDtos = orderDao.userOrderListDao("tiger");
		
		model.addAttribute("userOrderDtos", userOrderDtos);
		
		return "orderlist";
	}
	
}