package com.example.footballer.service;


import com.example.footballer.response.IamResponse;
import com.example.footballer.dto.FootballerDto;
import org.jetbrains.annotations.NotNull;

public interface FootballerService {

    IamResponse<FootballerDto> create(@NotNull FootballerDto footballerDto);

    IamResponse<FootballerDto> getById(@NotNull Integer id);

}
