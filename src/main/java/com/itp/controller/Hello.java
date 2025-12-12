package com.itp.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.itp.model.Player;

@Controller
public class Hello {
	
	Player player1 = new Player("Rohit",45,268);
	Player player2 = new Player("Kohil",18,367);
	Player player3 = new Player("Dhoni",7,400);
	Player player4 = new Player("Gill",77,120);
	
	List<Player> players = new ArrayList(Arrays.asList(player1,player2,player3,player4));
	
	
	@RequestMapping("/hello")
	public String greet(Model model) {
		String playerName = "Virat Kohil";
		model.addAttribute("player", playerName);
		return "test";
	}
	
	@RequestMapping("/mi")
	public String greet1(Model model) {
		
//		String name, int jno, int match
		Player player = new Player("Rohit",45,568);
		
		model.addAttribute("myplayer",player);
		return "cricket";
	}
	
	@RequestMapping("/player")
	public String greet2( Model model) {
		

		
		model.addAttribute("players",players);
		return "cricket";
	}
	
//	@RequestMapping("/addPlayerForm")
//	public String addPlayerForm(Model model) {
//		
////		String name, int jno, int match
//		Player addplayer = new Player();
//		
//		model.addAttribute("player",addplayer);
//		return "AddPlayerForm";
//	}
	
	@RequestMapping("/addPlayerForm")
	public ModelAndView addPlayerForm() {
		
		ModelAndView mav=new ModelAndView();
		mav.setViewName("AddPlayerForm");
		Player player1= new Player();
		mav.addObject("player", player1);

		return mav;
	}
	
	@RequestMapping("/addPlayer")
	public String addPlayer(@ModelAttribute Player player ,Model model) {
		
//		String name, int jno, int match
//		Player addplayer = new Player();
		model.addAttribute("player",player);
		players.add(player);
		
		return "redirect:/player";
	}
	
	@RequestMapping("/deletePlayer/{jno}")
	public String DeletePlayer(@PathVariable int jno) {
		Iterator<Player> itr = players.iterator();
		while(itr.hasNext()) {
			if(itr.next().getJno()==jno) {
				itr.remove();
			}
		}
		
		return "redirect:/player";
	}
	

	
		
		
		
		
}
