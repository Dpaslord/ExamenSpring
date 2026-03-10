package org.example.examenspringboot.model;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "Users")
public class UsersDB {
    private String _id;
    private String email;
    private String password;
}
