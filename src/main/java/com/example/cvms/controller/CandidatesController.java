package com.example.cvms.controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.cvms.services.CandidatesServices;
import com.example.cvms.entity.Candidates;

@RestController
@RequestMapping("/api")
public class CandidatesController {
    @Autowired
    private CandidatesServices candidatesServices;

    @GetMapping("/candidates")
	    public List<Candidates> find() {
	        return candidatesServices.getAll();
	}
    
    @PostMapping("/candidates/create")
		public String create(@RequestBody Candidates candidates) {
			try {
				candidates.setCandidateId(UUID.randomUUID().toString());
	        	candidatesServices.create(candidates);
				return "Candidate have been added.";	
			} catch (Exception e) {
				return e.getMessage();
			}
			
	}

	@PostMapping("/candidates/update/{id}")
		public String update(@PathVariable String id, @RequestBody Candidates candidates) {
			try {
				candidatesServices.update(id,candidates);
				return "Candidates have been updated.";
			} catch (Exception e) {
				return e.getMessage();
			}
	        
	}
	
	@PostMapping("/candidates/delete/{id}")
		public String delete(@PathVariable String id) {
			try {
				candidatesServices.delete(id);
				return "Candidates have been deleted.";
			} catch (Exception e) {
				return e.getMessage();
			}
	        
	}
}
