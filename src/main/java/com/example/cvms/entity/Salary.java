package com.example.cvms.entity;
import org.bson.types.Decimal128;
import org.springframework.data.annotation.Id;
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
@Document(collection = "salary")
public class Salary {
    @Id
    private String id;
    @NonNull
    private Decimal128 min;
    @NonNull
    private Decimal128 max;
    private Integer weight=0;
    // @NonNull
    // private String vacancyId;
}
