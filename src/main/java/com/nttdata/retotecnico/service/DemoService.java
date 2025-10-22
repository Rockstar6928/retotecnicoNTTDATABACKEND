package com.nttdata.retotecnico.service;



import com.nttdata.retotecnico.dto.RandomUser;
import com.nttdata.retotecnico.dto.RandomUserResponseDto;
import com.nttdata.retotecnico.request.ApiRequest;
import com.nttdata.retotecnico.response.GenericResponse;

import java.util.List;

public interface DemoService {
    GenericResponse<RandomUserResponseDto> obtenerUsuario(ApiRequest request);
}
