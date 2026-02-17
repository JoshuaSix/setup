package com.josh.setup.DTO;


import lombok.Data;

@Data
public class CatValuesDTO {
    private Long id;
    private String value;

    public CatValuesDTO(Long id, String value) {
        this.id = id;
        this.value = value;

    }
}
