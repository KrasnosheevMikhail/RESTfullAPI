package ru.netology.bffservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.bffservice.models.BffResponse;
import ru.netology.bffservice.service.BffService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/site-bff/user/")
public class BffController {

    private final BffService bffService;

    @GetMapping("/{userId}")
    public ResponseEntity<BffResponse> getUserProfileAndUserDataByUserId(@PathVariable int userId) {
        return bffService.getUserProfileAndUserDataByUserId(userId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());

    }


}
