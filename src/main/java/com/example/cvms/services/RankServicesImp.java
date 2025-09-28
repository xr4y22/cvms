package com.example.cvms.services;
import com.example.cvms.models.RankModel;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
public class RankServicesImp implements RankServices {
    public List<RankModel> ranks(List<List<RankModel>> rank){
        List<RankModel> newList = new ArrayList<>();
       
        int batchSize = 100;
         for (int i = 0; i < rank.size(); i += batchSize) {
             int endIndex = Math.min(i + batchSize, rank.size());
             List<List<RankModel>> currentBatch = rank.subList(i, endIndex);

             for(List<RankModel> item : currentBatch){
                for(RankModel item2 : item ){
                    Optional<RankModel> itemList = newList.stream().filter(x->x.getEmail().equals(item2.getEmail())).findFirst();
                    if(itemList.isPresent()){
                        itemList.get().setScore(itemList.get().getScore() + item2.getScore());
                    }else{
                         newList.add(item2);
                    }
                    
                    }
            }
         }
         
         AtomicInteger count=new AtomicInteger(0);
         Collections.sort(newList, new RankComparator());
         return newList.stream().map(item -> new RankModel(item.getName(),item.getEmail(),item.getScore(),count.incrementAndGet())) // Transform Person to UserDTO
                .collect(Collectors.toList());
        
    }
    
}

class RankComparator implements java.util.Comparator<RankModel> {
    @Override
    public int compare(RankModel a, RankModel b) {
        return b.getScore() - a.getScore();
    }
}
