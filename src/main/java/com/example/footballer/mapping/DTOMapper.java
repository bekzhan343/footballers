package com.example.footballer.mapping;

import com.example.footballer.dto.FootballerDto;
import com.example.footballer.entity.Footballer;
import org.springframework.stereotype.Component;

@Component
public class DTOMapper {

    public FootballerDto toDto(Footballer footballer){
        FootballerDto dto = new FootballerDto();
        dto.setId(footballer.getId());
        dto.setName(footballer.getName());
        dto.setAge(footballer.getAge());

        return dto;
    }

}
