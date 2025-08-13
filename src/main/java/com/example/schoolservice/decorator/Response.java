package com.example.schoolservice.decorator;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Response {

    int httpStatusCode;
    HttpStatus httpStatus;
    String description;

    public static Response getSuccessResponse(String message) {
        return new Response(HttpStatus.OK.value(), HttpStatus.OK, message);
    }

    public static Response getBadRequestResponse(String message) {
        return new Response(HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST, message);
    }
}
