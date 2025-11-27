package com.example.footballer.dto;

import lombok.*;

import java.io.Serializable;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class FootballerDto implements Serializable {

    private Integer id;
    private String name;
    private String age;
}
