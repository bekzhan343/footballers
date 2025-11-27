package com.example.footballer.controller;

import com.example.footballer.constants.ApiLogMessage;
import com.example.footballer.response.IamResponse;
import com.example.footballer.dto.FootballerDto;
import com.example.footballer.service.impl.FootballerServiceImpl;
import com.example.footballer.utils.ApiUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("${end.point.footballer}")
public class FootballerController {

    private final FootballerServiceImpl service;

    @PostMapping("${end.point.create}")
    public ResponseEntity<IamResponse<FootballerDto>> create(@RequestBody FootballerDto dto){
        IamResponse<FootballerDto> response = service.create(dto);

        log.trace(ApiLogMessage.CURRENT_METHOD_NAME.getMessage(), ApiUtils.getCurrentMethodName());

        return ResponseEntity.ok(response);
    }


    @GetMapping("${end.point.id}")
    public ResponseEntity<IamResponse<FootballerDto>> getByID(@PathVariable("id") Integer id){
        IamResponse<FootballerDto> response = service.getById(id);

        log.trace(ApiLogMessage.CURRENT_METHOD_NAME.getMessage(), ApiUtils.getCurrentMethodName());

        return ResponseEntity.ok(response);
    }

}
