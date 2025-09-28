package com.example.cvms.models;
import com.example.cvms.entity.*;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
 
import lombok.Data;
 
@Data
@AllArgsConstructor
@NoArgsConstructor
public class VacancyModel {
    private String name;
   // private String detail;
    private Age age;
    private Gender gender;
    private Salary salary;
}
