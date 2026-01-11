package com.LOVABLECLONE.LOVABLE.CLONE.dto.project;

import jakarta.validation.constraints.NotBlank;

public record ProjectRequest(@NotBlank String name) {


}
