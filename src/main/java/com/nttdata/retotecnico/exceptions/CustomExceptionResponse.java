package com.nttdata.retotecnico.exceptions;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class CustomExceptionResponse extends RuntimeException {
  private static final long serialVersionUID = 1L;
  private String description;
}
