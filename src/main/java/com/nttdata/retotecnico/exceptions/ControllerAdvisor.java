package com.nttdata.retotecnico.exceptions;

import com.nttdata.retotecnico.response.GenericResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
@Slf4j
public class ControllerAdvisor {


    @ExceptionHandler(Exception.class)
    public ResponseEntity<GenericResponse<Object>> generalException(Exception e) {
        return genericException(e);
    }

    public ResponseEntity<GenericResponse<Object>> genericException(Exception e) {
        e.printStackTrace();
        return new ResponseEntity<>(GenericResponse.builder()
                .message(e.getMessage())
                .success(false)
                .build(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
