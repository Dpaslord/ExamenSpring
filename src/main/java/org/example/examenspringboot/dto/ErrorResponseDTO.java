package org.example.examenspringboot.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

@Data
@AllArgsConstructor
@Getter
public class ErrorResponseDTO {
    private String message;
    private String error;
    private Integer errorCode;

    public ErrorResponseDTO() {}
}
