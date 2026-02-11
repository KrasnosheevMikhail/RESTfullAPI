package ru.netology.bffservice.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class UserProfile {
    private int id;
    private String name;
    private String address;
    private String phoneNumber;
    private String email;

}
