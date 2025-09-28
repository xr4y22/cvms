package com.example.cvms.models;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
 
import lombok.Data;
  
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RankModel {
    private String name;
    private String email;
    private Integer score;
    private Integer rank;
}
