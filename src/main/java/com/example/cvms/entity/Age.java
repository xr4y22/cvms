package com.example.cvms.entity;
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
@Document(collection = "age")
public class Age {
    @Id
    private String id;
    @NonNull
    private Integer min;
    @NonNull
    private Integer max;
    
    private Integer weight=0;
    // @NonNull
    // private String vacancyId;
}
