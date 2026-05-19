package com.zerohunger.service;

import com.zerohunger.dto.FoodResponse;
import com.zerohunger.model.FoodListing;
import com.zerohunger.model.FoodStatus;
import com.zerohunger.model.Role;
import com.zerohunger.model.User;
import com.zerohunger.repository.FoodListingRepository;
import com.zerohunger.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class FoodService {

    private final FoodListingRepository foodListingRepository;
    private final UserRepository userRepository;
    private final FileStorageService fileStorageService;

    public FoodService(FoodListingRepository foodListingRepository, UserRepository userRepository, FileStorageService fileStorageService) {
        this.foodListingRepository = foodListingRepository;
        this.userRepository = userRepository;
        this.fileStorageService = fileStorageService;
    }

    public FoodResponse addFood(Long donorId, String foodName, String quantity, LocalDateTime expiryTime, String location, MultipartFile image) {
        User donor = userRepository.findById(donorId)
                .orElseThrow(() -> new RuntimeException("Donor not found"));

        if (donor.getRole() != Role.DONOR) {
            throw new RuntimeException("Only donors can add food");
        }

        FoodListing listing = new FoodListing();
        listing.setDonor(donor);
        listing.setFoodName(foodName);
        listing.setQuantity(quantity);
        listing.setExpiryTime(expiryTime);
        listing.setStatus(FoodStatus.AVAILABLE);
        listing.setLocation(location == null ? null : location.trim());
        listing.setImageUrl(fileStorageService.storeImage(image));

        FoodListing saved = foodListingRepository.save(listing);
        return toResponse(saved);
    }

    public List<FoodResponse> getAllFoods() {
        return foodListingRepository.findAllByOrderByExpiryTimeAsc()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public FoodResponse acceptFood(Long foodId, Long ngoId) {
        User ngo = userRepository.findById(ngoId)
                .orElseThrow(() -> new RuntimeException("NGO user not found"));

        if (ngo.getRole() != Role.NGO) {
            throw new RuntimeException("Only NGO role can accept food");
        }

        FoodListing listing = foodListingRepository.findById(foodId)
                .orElseThrow(() -> new RuntimeException("Food not found"));

        if (listing.getStatus() == FoodStatus.ACCEPTED) {
            throw new RuntimeException("Food already accepted");
        }

        listing.setStatus(FoodStatus.ACCEPTED);
        listing.setAcceptedBy(ngo);
        FoodListing saved = foodListingRepository.save(listing);
        return toResponse(saved);
    }

    private FoodResponse toResponse(FoodListing listing) {
        return new FoodResponse(
                listing.getId(),
                listing.getDonor().getName(),
                listing.getFoodName(),
                listing.getQuantity(),
                listing.getExpiryTime(),
                listing.getStatus().name(),
                listing.getImageUrl(),
                listing.getLocation()
        );
    }
}
