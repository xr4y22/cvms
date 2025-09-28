package com.example.cvms.services;
import com.example.cvms.entity.Candidates;
import java.util.List;

public interface CandidatesServices {
    List<Candidates> getAll();
    void create(Candidates candidates) ;
    void update(String id, Candidates updatedCandidates);
    void delete(String id);
} 