package org.example.examenspringboot.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@Document(collection = "Items")
public class Item {
    @Id
    private String _id;
    private Integer id;
    private String title;
    private double price;
    private String description;
    private String category;
    private String image;
    private double rate;
    private int count;
    private String color;
    private String EAN;
    private String manufacturer;

}
