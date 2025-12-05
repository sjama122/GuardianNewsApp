package com.example.guardiannews.model;

public class NewsArticle {
    private String title;
    private String url;
    private String section;

    public NewsArticle(String title, String url, String section) {
        this.title = title;
        this.url = url;
        this.section = section;
    }

    public String getTitle() {
        return title;
    }

    public String getUrl() {
        return url;
    }

    public String getSection() {
        return section;
    }
}
