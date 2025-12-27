package com.student.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.student.model.Student;
import com.student.service.StudentService;

@RestController
public class StudentController {

@Autowired
private StudentService studentService;

@PostMapping("/save")
public Student saveData(@RequestBody Student st) {
	return studentService.saveData(st);
}
@GetMapping("/student/getbyId")
public Student getStudent(@RequestParam("id")Long id) {
	
Optional<Student> result=studentService.getDataById(id);

Student st= null;
if(result.isPresent()) {
st=result.get();
}
return st;

}
@GetMapping("/student/all")
public List<Student>getDataAll() {
List<Student> result=studentService.getDataAll();

return result;
}

@PutMapping("student/update")
public String updateDate(@RequestBody Student st) {
	String result=null;
	Long id=st.getId();
	if(id!=null) {
		studentService.saveData(st);
		result="data updated successfully";
	}else {
		result="data not updated successfully. Becuase id is missing ";
	}
	return result;
}



@DeleteMapping("/student/delete")
public String deleteStudent(@RequestParam("id") Long id) {
	
	return studentService.deleteData(id);
}
}
	
	
	


