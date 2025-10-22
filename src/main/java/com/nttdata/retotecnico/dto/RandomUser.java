package com.nttdata.retotecnico.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class RandomUser implements Serializable {
    private static final long serialVersionUID = 1L;

    private String gender;
    private UsuarioNombres name;
    private UsuarioUbicacion location;
    private String email;
    private UsuarioFechaNacimiento dob;
    private UsuarioFoto picture;
}
