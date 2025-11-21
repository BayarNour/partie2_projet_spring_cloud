package com.nour.poste.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PosteDto {
    private Long id;
    private String PosName;
    private String PosCode;

}
