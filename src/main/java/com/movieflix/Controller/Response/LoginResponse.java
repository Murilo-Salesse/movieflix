package com.movieflix.Controller.Response;

import lombok.Builder;

@Builder
public record LoginResponse(String token) {
}
