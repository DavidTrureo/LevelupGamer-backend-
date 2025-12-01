package com.backend.cartapp.models.dto;

public class ProductRequest {
    private String name;
    private String description;
    private Long price;
    private String imageUrl;
    private Boolean isFeatured;

    public String getName(){return name;}
    public void setName(String n){this.name=n;}

    public String getDescription(){return description;}
    public void setDescription(String d){this.description=d;}

    public Long getPrice(){return price;}
    public void setPrice(Long p){this.price=p;}

    public String getImageUrl(){return imageUrl;}
    public void setImageUrl(String url){this.imageUrl=url;}

    public Boolean getIsFeatured(){return isFeatured;}
    public void setIsFeatured(Boolean f){this.isFeatured=f;}
}
