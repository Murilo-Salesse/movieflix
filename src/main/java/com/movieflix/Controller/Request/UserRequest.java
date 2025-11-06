package com.movieflix.Controller.Request;

import lombok.Builder;

@Builder
public record UserRequest(String name, String email, String password) {
}
