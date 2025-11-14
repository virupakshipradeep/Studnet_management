package com.studentmanagement.demo.DTO;


public class AddCourseRequestDto {
    private String courseName;
    private String description;
    private Integer credits;

    public AddCourseRequestDto() {}

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getCredits() { return credits; }
    public void setCredits(Integer credits) { this.credits = credits; }
}