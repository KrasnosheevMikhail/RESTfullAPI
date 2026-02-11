package ru.netology.bffservice.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BffResponse {
    private UserProfile userProfile;
    private List<UserData> userData;

}
