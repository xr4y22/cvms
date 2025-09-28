package com.example.cvms.entity;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import com.mongodb.lang.NonNull;

import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
 


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "criteria")
public class Criteria {
    @Id
    private String criteriaId;
    @NonNull
    private String criteriaCode;
    private String criteriaType;
    private String detail;
    @NonNull
    private Integer weight;
   // @DBRef 
   // private Vacancy vacancy; 
}
