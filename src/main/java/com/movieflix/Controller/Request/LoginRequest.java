package com.movieflix.Controller.Request;

import lombok.Builder;

@Builder
public record LoginRequest(String email, String password) {
}
