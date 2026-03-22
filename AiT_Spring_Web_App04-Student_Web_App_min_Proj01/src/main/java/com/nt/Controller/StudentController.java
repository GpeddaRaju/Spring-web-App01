package com.nt.Controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.nt.Binding.Student;
import com.nt.Entity.StudentEntity;
import com.nt.repo.StudentRepo;

@Controller
public class StudentController {
	
	@Autowired
	private StudentRepo repo;
		
	//method to load student form
	
	@GetMapping("/")
	public String loadForm(Model model) {
		loadFormData(model);
		
		return "index";
	}
	
	public void loadFormData(Model model) {
		List<String> coursesList = new ArrayList<>();
		coursesList.add("java");
		coursesList.add("python");
		coursesList.add("AWS");
		coursesList.add("Devops");
		
		List<String> timingsList = new ArrayList<>();
		timingsList.add("Morning");
		timingsList.add("Afternoon");
		timingsList.add("Evening");
		
		Student student = new Student();
		
		model.addAttribute("courses", coursesList);
		model.addAttribute("timings", timingsList);
		model.addAttribute("student", student);
	}
	
	//method to save student form data
	
	@PostMapping("/save")
	public String handleSubmit(Student s, Model model) {
		//logic to save
		
		StudentEntity entity = new StudentEntity();
		
		//copy data from binding obj to entity obj
		
		BeanUtils.copyProperties(s, entity);
		entity.setTimings(Arrays.toString(s.getTimings()));
		repo.save(entity);
		
		model.addAttribute("msg", "Student saved");
		loadFormData(model);
		return "index";
	}
	
	@GetMapping("/viewStudent")
	public String viewStudentsData(Model model) {
		
		List<StudentEntity> studentList = repo.findAll();
		model.addAttribute("students", studentList);
		return "data";
	}
	
	
}
