package com.nttdata.retotecnico.controller;

import com.nttdata.retotecnico.dto.RandomUserResponseDto;
import com.nttdata.retotecnico.request.ApiRequest;
import com.nttdata.retotecnico.response.GenericResponse;
import com.nttdata.retotecnico.service.DemoService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin("*")
public class ApiController {

    private final DemoService demoService;

    public ApiController(DemoService demoService) {
        this.demoService = demoService;
    }


    @PostMapping("/usuarios")
    public GenericResponse<RandomUserResponseDto> obtenerEmpleados(
            @RequestBody ApiRequest request
    ) {
        return demoService.obtenerUsuario(request);
    }

}
