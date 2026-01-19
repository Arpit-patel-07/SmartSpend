package com.example.smartSpend.service;

import com.example.smartSpend.converter.CategoryConverter;
import com.example.smartSpend.dtos.CategoryResponse;
import com.example.smartSpend.entity.Category;
import com.example.smartSpend.entity.Profile;
import com.example.smartSpend.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryService {

        @Autowired
        private CategoryRepository categoryRepository;

        @Autowired
        private ProfileService profileService;

        // saveCategory Method()
        public CategoryResponse saveCategory(Category category){
            Profile profile = profileService.getCurrentProfile();
            category.setProfile(profile);
            String name = category.getCategoryName();
            if(categoryRepository.existsByCategoryNameAndProfileId(name,profile.getId())){
                throw  new RuntimeException("Category Already Their !");
            }
            Category savecategory = categoryRepository.save(category);
            return CategoryConverter.categoryToCategoryResponse(savecategory);
        }

        // getAllCategories Method()
        public List<CategoryResponse> getAllCategories(){
            Profile profile = profileService.getCurrentProfile();
            List<Category> categoryLists = categoryRepository.findByProfileId(profile.getId());
            List<CategoryResponse> categoryResponsesLists = new ArrayList<>();

            for(Category category : categoryLists){
                CategoryResponse categoryResponse = CategoryConverter.categoryToCategoryResponse(category);
                categoryResponsesLists.add(categoryResponse);
            }
            return categoryResponsesLists;
        }

        // getAllCategoryResponse Method()
        public List<CategoryResponse> getAllCategoriesOfCurrentUserByType(String type){
            Profile profile = profileService.getCurrentProfile();
            List<Category> categoryLists = categoryRepository.findByTypeAndProfileId(type,profile.getId());
            List<CategoryResponse> categoryResponsesLists = new ArrayList<>();
            for(Category category : categoryLists){
                CategoryResponse categoryResponse = CategoryConverter.categoryToCategoryResponse(category);
                categoryResponsesLists.add(categoryResponse);
            }
            return  categoryResponsesLists;
        }

        //UpdateCategories Method()
        public String updateCategory(Category category, long id){

            Category existsCategory = categoryRepository.findById(id).get();
            existsCategory.setCategoryName(category.getCategoryName());
            existsCategory.setType(category.getType());
            categoryRepository.save(existsCategory);
            return "Category Updated Successfully !";
        }
}
