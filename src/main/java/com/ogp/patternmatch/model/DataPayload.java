package com.ogp.patternmatch.model;

public class DataPayload {

    public String slug;
    public String title;
    public String content;

    public DataPayload() {}

    public DataPayload(String slug, String title, String content) {
        this.slug = slug;
        this.title = title;
        this.content = content;
    }
}
