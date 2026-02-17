package com.josh.setup.model;
import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "cat_values")
@Data
public class CatValue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "val")
    private String val;   // male, female, ghana, admin

    private Boolean active = true;

    @ManyToOne
    @JoinColumn(name = "cat_id")
    @JsonBackReference
    private Cat cat;

    public String getValue() {
        return val;
    }

    public void setValue(String value) {
        this.val = value;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public Cat getCat() {
        return cat;
    }

    public void setCat(Cat cat) {
        this.cat = cat;
    }

    public boolean isActive() {
        return active;
    }
}


