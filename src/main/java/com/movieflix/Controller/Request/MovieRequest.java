package com.movieflix.Controller.Request;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotEmpty;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

@Builder
public record MovieRequest(
        @NotEmpty(message = "Titulo é obrigatório obrigatório.") String title,
        String description,
        LocalDateTime releaseDate,
        double rating,
        List<Long> categories,
        List<Long> streamings
) {
}
