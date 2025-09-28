package com.example.cvms.entity;
 
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import com.mongodb.lang.NonNull;

import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
//import lombok.Builder;
import lombok.Data;
 


@Data
//@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "vacancy")
public class Vacancy {
    @Id
    private String vacancyId;
    @NonNull
    private String name;
  
    @DBRef // Annotation to indicate a reference to another document
    @NonNull
    private Age age;
    @DBRef // Annotation to indicate a reference to another document
    @NonNull
    private Gender gender;
    @DBRef // Annotation to indicate a reference to another document
    @NonNull
    private Salary salary;
    //private List<Criteria> criteria = new ArrayList<>();
    
}
