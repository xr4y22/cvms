package com.example.cvms.entity;
import java.time.LocalDate;

import org.bson.types.Decimal128;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.mongodb.lang.NonNull;

import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
  import org.springframework.data.mongodb.core.index.Indexed;

@Document
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Candidates {
    @Id
    private String candidateId;
    @NonNull
    private String name;
    @Indexed(unique = true)
    @NonNull
    private String email;
    @NonNull
    private LocalDate birthDate;
    @NonNull
    private String gender;
    @NonNull
    private Decimal128 currentSalary;
}
