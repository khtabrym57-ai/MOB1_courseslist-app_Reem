package com.example.app5;

public class Topic {
    private final String title;
    private final int courseCount;
    private final int imageResId;

    public Topic(String title, int courseCount, int imageResId) {
        this.title = title;
        this.courseCount = courseCount;
        this.imageResId = imageResId;
    }

    public String getTitle() {
        return title;
    }

    public int getCourseCount() {
        return courseCount;
    }

    public int getImageResId() {
        return imageResId;
    }
}
