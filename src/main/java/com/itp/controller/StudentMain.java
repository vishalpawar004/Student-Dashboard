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

import com.itp.model.Student;

@Controller
public class StudentMain {	

	Student student = new Student(25,"Alice","BCA",85.6);
	Student student2 = new Student(30,"John","Bsc",62.6);
	Student student3 = new Student(55,"Hema","Btech",70.6);
	List<Student> list = new ArrayList<>(Arrays.asList(student,student2,student3));
	
	
	@RequestMapping("/student")
	public String StudentDisplay(Model model) {
//		int rno, String sname, String cource, double per
		
		model.addAttribute("students",list);
		return "Student";
		
	}
	
	@RequestMapping("/addStudentForm")
	public ModelAndView addStudentForm() {
		ModelAndView mav =new  ModelAndView();
		mav.setViewName("AddStudentForm");
		Student student1 = new Student();
		mav.addObject("addStudent", student1);
		
		
		return mav;
	}
	
	@RequestMapping("/addStudent")
	public String AddStudent(@ModelAttribute Student student,Model model) {
		
		model.addAttribute("student",student);
		list.add(student);
		return "redirect:/student";
	}

	@RequestMapping("/deleteStudent/{rno}")
	public String DeleteStudent(@PathVariable int rno) {
		Iterator<Student> itr =  list.iterator();
		while(itr.hasNext()) {
			if(itr.next().getRno()==rno) {
				itr.remove();
			}
		}
		return "redirect:/student";
	}
}
