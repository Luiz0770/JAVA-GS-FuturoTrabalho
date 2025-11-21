package com.fiap.futurotrabalho.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class TrackDTO {

    private Integer id;
    private String title;
    private String description;
    private Integer duration;
}
