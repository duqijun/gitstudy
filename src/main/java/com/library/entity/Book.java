package com.library.entity;

import java.sql.Timestamp;

public class Book {
    private int id;
    private String name;
    private String author;
    private String publisher;
    private String publishTime;
    private String description;
    private String image;
    private int stock;

    public Book() {}

    public Book(String name, String author, String publisher, String publishTime, String description, String image) {
        this.name = name;
        this.author = author;
        this.publisher = publisher;
        this.publishTime = publishTime;
        this.description = description;
        this.image = image;
        this.stock = 1;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public String getPublishTime() {
        return publishTime;
    }

    public void setPublishTime(String publishTime) {
        this.publishTime = publishTime;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}
