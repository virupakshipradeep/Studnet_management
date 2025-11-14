package com.studentmanagement.demo.DTO;

public class AddStudentRequestDto {

    private String name;
    private String email;

    public AddStudentRequestDto() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return "AddStudentRequestDto{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}