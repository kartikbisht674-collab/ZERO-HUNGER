package com.zerohunger.controller;

import com.zerohunger.dto.FoodResponse;
import com.zerohunger.service.FoodService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api")
public class FoodController {

    private final FoodService foodService;

    public FoodController(FoodService foodService) {
        this.foodService = foodService;
    }

    @PostMapping("/donor/add-food")
    public ResponseEntity<FoodResponse> addFood(
            @RequestParam Long donorId,
            @RequestParam String foodName,
            @RequestParam String quantity,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime expiryTime,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) MultipartFile image
    ) {
        return ResponseEntity.ok(foodService.addFood(donorId, foodName, quantity, expiryTime, location, image));
    }

    @GetMapping("/foods")
    public ResponseEntity<List<FoodResponse>> getFoods() {
        return ResponseEntity.ok(foodService.getAllFoods());
    }

    @PostMapping("/ngo/accept/{foodId}")
    public ResponseEntity<FoodResponse> acceptFood(@PathVariable Long foodId, @RequestParam Long ngoId) {
        return ResponseEntity.ok(foodService.acceptFood(foodId, ngoId));
    }
}
