package com.example.footballer.service.impl;

import com.example.footballer.constants.ApiDataExistsMessage;
import com.example.footballer.constants.ApiNotFoundMessage;
import com.example.footballer.exceptions.DataExistsException;
import com.example.footballer.exceptions.NotFoundException;
import com.example.footballer.mapping.DTOMapper;
import com.example.footballer.response.IamResponse;
import com.example.footballer.dto.FootballerDto;
import com.example.footballer.entity.Footballer;
import com.example.footballer.mapping.EntityMapper;
import com.example.footballer.repository.FootballRepository;
import com.example.footballer.service.FootballerService;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FootballerServiceImpl implements FootballerService {

    private final FootballRepository repository;
    private final EntityMapper mapper;
    private final DTOMapper dtoMapper;

    @Override
    public IamResponse<FootballerDto> create(@NotNull FootballerDto dto){
        if (repository.existsByName(dto.getName())){
            throw new DataExistsException(ApiDataExistsMessage.DATA_ALREADY_EXISTS_INFO.getMessage(dto.getName()));
        }

        Footballer footballer = mapper.toEntity(dto);

        repository.save(footballer);

        return IamResponse.createdSuccessfully(dto);
    }



    @Override
    public IamResponse<FootballerDto> getById(@NotNull Integer id) {
        Footballer footballer = repository
                .findById(id)
                .orElseThrow(()
                        -> new NotFoundException(ApiNotFoundMessage.NOT_FOUND_MESSAGE.getMessage(id)));

        FootballerDto dto = dtoMapper.toDto(footballer);

        return IamResponse.createdSuccessfully(dto);
    }
}
