package shakh.university.dto;

import java.time.LocalDate;

public class CreateStudentRequest {
    public String firstName;
    public String lastName;
    public String email;

    public String address;
    public String phone;
    public LocalDate birthDate;
}