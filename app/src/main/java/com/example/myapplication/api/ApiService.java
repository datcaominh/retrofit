package com.example.myapplication.api;

import com.example.myapplication.model.CategoryResponse;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {

    @GET("appfoods/categories.php")
    Call<CategoryResponse> getCategories();


}
