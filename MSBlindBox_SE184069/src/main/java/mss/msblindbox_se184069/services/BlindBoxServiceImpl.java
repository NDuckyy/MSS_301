package mss.msblindbox_se184069.services;

import jakarta.transaction.Transactional;
import mss.msblindbox_se184069.dtos.ApiResponse;
import mss.msblindbox_se184069.dtos.CreateBlindboxForBrandService;
import mss.msblindbox_se184069.dtos.CreateBlindboxRequest;
import mss.msblindbox_se184069.pojos.BlindBoxCategories;
import mss.msblindbox_se184069.pojos.BlindBoxes;
import mss.msblindbox_se184069.repositories.BlindBoxCategoriesRepository;
import mss.msblindbox_se184069.repositories.BlindBoxRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Date;
import java.util.List;

@Service
public class BlindBoxServiceImpl implements BlindboxService{
    @Autowired
    private BlindBoxRepository blindBoxRepository;

    @Autowired
    private BlindBoxCategoriesRepository blindBoxCategoriesRepository;

    @Autowired
    private BrandService brandService;
    @Override
    public ApiResponse<List<BlindBoxes>> getAllBlindboxes() {
        List<BlindBoxes> blindBoxes = blindBoxRepository.findAll();
        return ApiResponse.ok(blindBoxes, "Fetched all blind boxes successfully");
    }

    @Override
    public ApiResponse<String> deleteBlindbox(int id) {
        BlindBoxes blindbox = blindBoxRepository.findById(id).orElse(null);
        if(blindbox != null) {
            blindBoxRepository.delete(blindbox);
            brandService.delete(blindbox.getId());
            return ApiResponse.ok("Blindbox " + id + " deleted successfully", "Deletion successful");
        } else {
            return ApiResponse.error(404, "Blindbox not found.");
        }
    }

    @Override
    @Transactional
    public ApiResponse<String> addBlindbox(CreateBlindboxRequest blindbox) {
        BlindBoxCategories category = blindBoxCategoriesRepository.findById(blindbox.getCategory()).orElse(null);
        if(category == null) {
            return ApiResponse.error(404, "Category not found.");
        }
        BlindBoxes newBlindbox = new BlindBoxes();
        newBlindbox.setName(blindbox.getName());
        newBlindbox.setCategory(category);
        newBlindbox.setRarity(blindbox.getRarity());
        newBlindbox.setPrice(blindbox.getPrice());
        newBlindbox.setBrandId(blindbox.getBrandId());
        newBlindbox.setReleaseDate(Date.from(Instant.now()));
        newBlindbox.setStock(blindbox.getStock());
        blindBoxRepository.save(newBlindbox);
        CreateBlindboxForBrandService createBlindboxForBrandService = new CreateBlindboxForBrandService();
        createBlindboxForBrandService.setId(newBlindbox.getId());
        createBlindboxForBrandService.setBrandId(newBlindbox.getBrandId());
        createBlindboxForBrandService.setCategory(newBlindbox.getCategory().getId());
        createBlindboxForBrandService.setName(newBlindbox.getName());
        createBlindboxForBrandService.setRarity(newBlindbox.getRarity());
        createBlindboxForBrandService.setPrice(newBlindbox.getPrice());
        createBlindboxForBrandService.setReleaseDate(newBlindbox.getReleaseDate());
        createBlindboxForBrandService.setStock(newBlindbox.getStock());
        brandService.create(createBlindboxForBrandService);
        return ApiResponse.ok("Blindbox added successfully", "Addition successful");
    }

    @Override
    public ApiResponse<String> updateBlindbox(int id, CreateBlindboxRequest blindbox) {
        BlindBoxes existingBlindbox = blindBoxRepository.findById(id).orElse(null);
        if(existingBlindbox == null) {
            return ApiResponse.error(404, "Blindbox not found.");
        }
        BlindBoxCategories category = blindBoxCategoriesRepository.findById(blindbox.getCategory()).orElse(null);
        if(category == null) {
            return ApiResponse.error(404, "Category not found.");
        }
        existingBlindbox.setName(blindbox.getName());
        existingBlindbox.setCategory(category);
        existingBlindbox.setRarity(blindbox.getRarity());
        existingBlindbox.setPrice(blindbox.getPrice());
        existingBlindbox.setStock(blindbox.getStock());
        blindBoxRepository.save(existingBlindbox);
        CreateBlindboxForBrandService createBlindboxForBrandService = new CreateBlindboxForBrandService();
        createBlindboxForBrandService.setId(existingBlindbox.getId());
        createBlindboxForBrandService.setBrandId(existingBlindbox.getBrandId());
        createBlindboxForBrandService.setCategory(existingBlindbox.getCategory().getId());
        createBlindboxForBrandService.setName(existingBlindbox.getName());
        createBlindboxForBrandService.setRarity(existingBlindbox.getRarity());
        createBlindboxForBrandService.setPrice(existingBlindbox.getPrice());
        createBlindboxForBrandService.setReleaseDate(existingBlindbox.getReleaseDate());
        createBlindboxForBrandService.setStock(existingBlindbox.getStock());
        brandService.updateBlindbox(id, createBlindboxForBrandService);
        return ApiResponse.ok("Blindbox updated successfully", "Update successful");
    }

    @Override
    public ApiResponse<BlindBoxes> getBlindboxById(int id) {
        BlindBoxes blindbox = blindBoxRepository.findById(id).orElse(null);
        if(blindbox == null) {
            return ApiResponse.error(404, "Blindbox not found.");
        }
        return ApiResponse.ok(blindbox, "Fetched blindbox successfully");
    }

}
