package ru.netology.bffservice.service;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import ru.netology.bffservice.models.BffResponse;
import ru.netology.bffservice.models.UserData;
import ru.netology.bffservice.models.UserProfile;

import java.util.List;
import java.util.Optional;

@Service
public class BffService {
    @Value("${user.service.uri}")
    private String userServiceURI;
    @Value("${order.service.uri}")
    private String orderServiceURI;

    public UserProfile getUserProfileById(int userId) {
        String uri = userServiceURI + "/" + userId;
        RestTemplate restTemplate = new RestTemplate();
        UserProfile userProfile = restTemplate.getForObject(uri, UserProfile.class);
        System.out.println(userProfile);
        return userProfile;
    }

    public List<UserData> getUserDataListByUserId(int userId) {
        String uri = orderServiceURI + "/" + userId;
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<List<UserData>> response = restTemplate.exchange(
                uri,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<UserData>>() {
                }
        );
        List<UserData> userDataList = response.getBody();
        System.out.println(userDataList);
        return userDataList;
    }

    public Optional<BffResponse> getUserProfileAndUserDataByUserId(int userId) {
        Optional<UserProfile> userProfile = Optional.ofNullable(getUserProfileById(userId));
        if (userProfile.isEmpty()) {
            Optional<BffResponse> response = Optional.empty();
            return response;
        }
        List<UserData> userDataList = getUserDataListByUserId(userId);
        BffResponse bffResponse = new BffResponse(userProfile.get(), userDataList);
        return Optional.of(bffResponse);
    }

}
