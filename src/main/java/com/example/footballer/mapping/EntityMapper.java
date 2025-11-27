package com.example.footballer.mapping;

import com.example.footballer.dto.FootballerDto;
import com.example.footballer.entity.Footballer;
import org.springframework.stereotype.Component;

@Component
public class EntityMapper {

    public Footballer toEntity(FootballerDto dto){
        Footballer footballer = new Footballer();
        footballer.setId(dto.getId());
        footballer.setName(dto.getName());
        footballer.setAge(dto.getAge());

        return footballer;
    }

}
