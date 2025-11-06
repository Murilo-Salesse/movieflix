package com.movieflix.Mapper;

import com.movieflix.Controller.Request.CategoryRequest;
import com.movieflix.Controller.Response.CategoryResponse;
import com.movieflix.Entity.Category;
import lombok.experimental.UtilityClass;

@UtilityClass
public class CategoryMapper {

    public static Category toCategory(CategoryRequest categoryRequest) {
        return Category
                .builder()
                .name(categoryRequest.name())
                .build();
    }

    public static CategoryResponse toCategoryResponse(Category categoryResponse) {
    return CategoryResponse
            .builder()
            .id(categoryResponse.getId())
            .name(categoryResponse.getName())
            .build();
    }
}
