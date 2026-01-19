package com.example.smartSpend.converter;

import com.example.smartSpend.dtos.CategoryRequest;
import com.example.smartSpend.dtos.CategoryResponse;
import com.example.smartSpend.entity.Category;
import com.example.smartSpend.entity.Profile;
import com.example.smartSpend.repository.CategoryRepository;
import com.example.smartSpend.repository.ProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;

public class CategoryConverter {

     public static  CategoryResponse categoryToCategoryResponse(Category category){

         return CategoryResponse.builder()
                 .id(category.getId())
                 .categoryName(category.getCategoryName())
                 .type(category.getType())
                 .icon(category.getIcon())
                 .createdAt(category.getCreatedAt())
                 .updatedAt(category.getUpdatedAt())
                 .profileId(category.getProfile().getId())
                 .build();
     }

     public static  Category categoryRequestToCategory(CategoryRequest categoryRequest){
         return Category.builder()
                 .categoryName(categoryRequest.getCategoryName())
                 .type(categoryRequest.getType())
                 .build();
     }
}
