package com.movieflix.Mapper;


import com.movieflix.Controller.Request.StreamingRequest;
import com.movieflix.Controller.Response.StreamingResponse;
import com.movieflix.Entity.Streaming;
import lombok.experimental.UtilityClass;

@UtilityClass
public class StreamingMapper {

    // Transforma para Model
    public static Streaming toStreaming(StreamingRequest request) {
        return Streaming
                .builder()
                .name(request.name())
                .build();
    }

    // Transforma para DTO
    public static StreamingResponse toStreamingResponse(Streaming streaming) {
        return StreamingResponse
                .builder()
                .id(streaming.getId())
                .name(streaming.getName())
                .build();
    }
}
