package mss.msbrand_se184069.services;

import lombok.Setter;
import mss.msbrand_se184069.dtos.ApiResponse;
import mss.msbrand_se184069.dtos.CreateBlindboxRequest;
import mss.msbrand_se184069.pojos.BlindBoxes;
import mss.msbrand_se184069.pojos.Brands;
import mss.msbrand_se184069.repositories.BlindBoxRepository;
import mss.msbrand_se184069.repositories.BrandRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BrandServiceImpl implements BrandService{
    @Autowired
    private BlindBoxRepository blindBoxRepository;

    @Autowired
    private BrandRepository brandRepository;
    @Override
    public ApiResponse<String> delete(int id) {
        if(blindBoxRepository.existsById(id)) {
            blindBoxRepository.deleteById(id);
            return ApiResponse.ok("Brand " + id + " deleted successfully", "Deletion successful");
        } else {
            return ApiResponse.error(404, "Brand not found.");
        }
    }

    @Override
    public ApiResponse<String> addBlindbox(CreateBlindboxRequest blindbox) {
        Brands brand = brandRepository.findById(blindbox.getBrandId()).orElse(null);
        if(brand == null) {
            return ApiResponse.error(404, "Brand not found.");
        }
        BlindBoxes newBlindbox = new BlindBoxes();
        newBlindbox.setId(blindbox.getId());
        newBlindbox.setName(blindbox.getName());
        newBlindbox.setRarity(blindbox.getRarity());
        newBlindbox.setPrice(blindbox.getPrice());
        newBlindbox.setBrand(brand);
        newBlindbox.setCategory(blindbox.getCategory());
        newBlindbox.setStock(blindbox.getStock());
        newBlindbox.setReleaseDate(blindbox.getReleaseDate());
        blindBoxRepository.save(newBlindbox);
        return ApiResponse.ok("Blindbox added successfully", "Addition successful");
    }

    @Override
    public ApiResponse<String> updateBlindbox(int id, CreateBlindboxRequest blindbox) {
        BlindBoxes existingBlindbox = blindBoxRepository.findById(id).orElse(null);
        if(existingBlindbox == null) {
            return ApiResponse.error(404, "Blindbox not found.");
        }
        existingBlindbox.setName(blindbox.getName());
        existingBlindbox.setRarity(blindbox.getRarity());
        existingBlindbox.setPrice(blindbox.getPrice());
        existingBlindbox.setStock(blindbox.getStock());
        blindBoxRepository.save(existingBlindbox);
        return ApiResponse.ok("Blindbox updated successfully", "Update successful");
    }
}
