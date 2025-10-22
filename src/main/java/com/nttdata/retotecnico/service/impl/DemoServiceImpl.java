package com.nttdata.retotecnico.service.impl;

import com.nttdata.retotecnico.dto.RandomUserResponseDto;
import com.nttdata.retotecnico.request.ApiRequest;
import com.nttdata.retotecnico.response.GenericResponse;
import com.nttdata.retotecnico.service.DemoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Service(value = "demoService")
@Slf4j
public class DemoServiceImpl implements DemoService {

    private final RestTemplate restTemplate;
    @Value("${cliente.uri}")
    public String clienteUri;

    public DemoServiceImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public GenericResponse<RandomUserResponseDto> obtenerUsuario(ApiRequest request) {
        RandomUserResponseDto responseDto = consumoUsuario(request);
        return GenericResponse.<RandomUserResponseDto>builder()
                .data(responseDto)
                .message("Usuarios obtenidos correctamente")
                .success(true)
                .build();
    }

    private RandomUserResponseDto consumoUsuario(ApiRequest request) {
        String uri = buildUri(request);
        log.info("Uri: {}", uri);
        RandomUserResponseDto body = restTemplate.getForObject(uri, RandomUserResponseDto.class);
        log.info("Respuesta recibida: {}", body);
        if (body == null) {
            throw new IllegalStateException("El servicio de usuarios aleatorios no retornó información.");
        }
        return body;
    }

    private String buildUri(ApiRequest request) {
        if (request == null || request.getCantidadUsuarios() == null) {
            return clienteUri;
        }
        return UriComponentsBuilder.fromUriString(clienteUri)
                .replaceQueryParam("results", request.getCantidadUsuarios())
                .build(true)
                .toUriString();
    }

}
