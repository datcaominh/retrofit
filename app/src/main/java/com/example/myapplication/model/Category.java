package com.example.myapplication.model;

import com.google.gson.annotations.SerializedName;

public class Category {

    @SerializedName("strCategory")
    private String name;

    @SerializedName("strCategoryThumb")
    private String thumbnail;

    public String getName() {
        return name;
    }

    public String getThumbnail() {
        return thumbnail;
    }
}
