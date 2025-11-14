package com.sbproject.crm01.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.sbproject.crm01.entity.Member;

@Controller
public class MainContoller {
	
	// 역할에 따른 웹사이트 이동
	
	// 일반 회원(Role.USER) - 회원가입, 로그인, 구매상담, 시승신청
	@GetMapping("/cars")
	public String requestMain() {
		return "redirect:/cars";
	
	// 딜러(매니저) (Role.MANAGER) - 회원관리, 구매관리, 시승관리
	@GetMapping("/manager/profile")
	public String requestManagerprofile(Model model) {
		Member manager = memberService.findByMemberId("manager");
		List<Member> customerList = memberService.findByRole("USER");
		
		model.addAttribute("manager")
		return "redirect:/manager/profile";
	}
	
	@GetMapping("/manager/notifications")
	public String requestManager2() {
		return "/manager/notifications";
	}
	
	@GetMapping("/manager/tables")
	public String requestManager3() {
		return "/manager/tables";
	}
	
	@GetMapping("/manager/billing")
	public String requestManager4() {
		return "/manager/billing";
	}
	
	// 관리자 (Role.ADMIN) - 실적 확인
	@GetMapping("/admin")
	public String requestAdmin() {
		return "/admin/index";
	}

}
