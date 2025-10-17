package com.jfs.controller;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.jfs.dao.ManagersRepository;
import com.jfs.model.Managers;
import com.jfs.service.ManagersService;

@RestController
@RequestMapping("/managers")
public class ManagersController {

    private final ManagersRepository managersRepository;
	
	@Autowired
	ManagersService managersService;

    ManagersController(ManagersRepository managersRepository) {
        this.managersRepository = managersRepository;
    }
	
	@PostMapping("/add")
	public ResponseEntity<Managers> addManager(@RequestParam() String name){
		Managers manager = managersService.addManager(name);
		return ResponseEntity.status(HttpStatus.CREATED).body(manager);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Managers> getManager(@PathVariable() long id){
		Managers manager = managersService.getManager(id);
		return ResponseEntity.status(HttpStatus.OK).body(manager);	
	}
	
	@PutMapping("/update")
	public ResponseEntity<Managers> updateName(@RequestBody Managers manager){
		Managers updatedManager = managersService.updateName(manager);
		return ResponseEntity.status(HttpStatus.OK).body(manager);
		
	}
	
	@DeleteMapping("/delete")
	public ResponseEntity<String> deleteManager(@RequestParam() long id){
		managersService.deleteManager(id);
		return ResponseEntity.noContent().build();
	}
	
	
}
