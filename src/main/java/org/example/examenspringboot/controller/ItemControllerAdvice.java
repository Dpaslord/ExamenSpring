package org.example.examenspringboot.controller;

import org.example.examenspringboot.exception.ItemNotFoundException;
import org.example.examenspringboot.dto.ErrorResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
class ItemControllerAdvice {

    @ExceptionHandler(ItemNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleTeamNotFoundException(ItemNotFoundException e) {
        ErrorResponseDTO responseDTO = new ErrorResponseDTO("Team not found", "NOT_FOUND", 404);

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                .body(responseDTO);
    }
}
