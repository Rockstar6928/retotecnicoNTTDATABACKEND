package com.nttdata.retotecnico.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class ApiRequest implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer cantidadUsuarios;

}
