package com.LOVABLECLONE.LOVABLE.CLONE.errors;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

import java.lang.reflect.Type;
@Getter
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE ,makeFinal = true)
public class BadRequestException extends RuntimeException{

    String message;
}
