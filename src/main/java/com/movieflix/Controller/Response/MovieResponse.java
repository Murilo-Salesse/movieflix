package com.movieflix.Controller.Response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

@Builder
public record MovieResponse(Long id,
                            String title,
                            String description,

                            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
                            LocalDateTime releaseDate,

                            double rating,
                            List<CategoryResponse> categories,
                            List<StreamingResponse> streamings) {
}
