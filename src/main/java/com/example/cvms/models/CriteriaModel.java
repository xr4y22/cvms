package com.example.cvms.models;
 
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
 
import lombok.Data;
 

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CriteriaModel {
    private String criteriaCode;
    private String criteriaType;
    private String detail;
    private Integer weight;
}
