package com.josh.setup.DTO;


import lombok.Data;

import java.util.List;

@Data
public class CatDTO {
    private Long id;
    private String code;
    private String name;
    private List<CatValuesDTO> values;

    public CatDTO(Long id, String code, String name, List<CatValuesDTO> values) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.values = values;
    }

    public Long getId() { return id; }
    public String getCode() { return code; }
    public String getName() { return name; }
    public List<CatValuesDTO> getValues() { return values; }

}
