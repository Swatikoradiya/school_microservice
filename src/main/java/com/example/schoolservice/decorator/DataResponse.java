package com.example.schoolservice.decorator;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@NoArgsConstructor
public class DataResponse<T> {

    T data;
    Response status;
}
