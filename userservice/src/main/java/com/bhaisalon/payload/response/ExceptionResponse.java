package com.bhaisalon.payload.response;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class ExceptionResponse {

    private String message;
    private String error;
    private LocalDate timestamp;

}
