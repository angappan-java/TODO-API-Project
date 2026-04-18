package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TodoService {
	@Autowired
    private Todorepository todorep;
	
	public Todo createTodo(Todo todo) {
		return todorep.save(todo);
	}
	public Todo getone(int id) {
		return todorep.findById(id).orElseThrow(()->new RuntimeException("Todo Not Found"));
	}
	public List<Todo> getall(){
		return todorep.findAll();
	}
	public Todo update(Todo todo) {
		return todorep.save(todo);
	}
	public void deletebyid(int id) {
		 todorep.delete(getone(id));
	}
}
