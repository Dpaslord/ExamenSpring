package org.example.examenspringboot.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Estadistic {
    private int count;
    private List<Item> items;
    private List<String> manufacturer;
}
