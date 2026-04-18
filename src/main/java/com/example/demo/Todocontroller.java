package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping("/api/todo")
public class Todocontroller {
	@Autowired 
	private TodoService todoservice;
	
	@PostMapping("/create")
	ResponseEntity<Todo> createone(@RequestBody Todo todo) {
		return new ResponseEntity<>(todoservice.createTodo(todo),HttpStatus.CREATED );
	}
	@GetMapping("/get/{id}")
	ResponseEntity<Todo> getonebyid(@PathVariable int id){
	try {
		Todo tod=todoservice.getone(id);
			return new ResponseEntity<>(tod,HttpStatus.OK); 
			
		
		}catch(RuntimeException ex) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
			
	}
	@GetMapping
	ResponseEntity<List<Todo>> getalltodo(){
		return new ResponseEntity<List<Todo>>(todoservice.getall(),HttpStatus.OK);
	}
	@PutMapping("/update")
    ResponseEntity<Todo> updatedata(@RequestBody Todo todo){
    	  return new ResponseEntity<>(todoservice.update(todo),HttpStatus.OK);
    }
	@DeleteMapping("/delete/{id}")
	void deletedate( @PathVariable int id) {
		todoservice.deletebyid(id);
	}


			
		
		

}
