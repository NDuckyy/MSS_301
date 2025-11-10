package mss.msbrand_se184069.controllers;

import mss.msbrand_se184069.dtos.ApiResponse;
import mss.msbrand_se184069.dtos.CreateBlindboxRequest;
import mss.msbrand_se184069.services.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/brand")
public class BrandController {
    @Autowired
    private BrandService brandService;

    @PostMapping
    public ResponseEntity<ApiResponse<String>> createBrand(@RequestBody CreateBlindboxRequest createBlindboxRequest) {
        return ResponseEntity.ok(brandService.addBlindbox(createBlindboxRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable int id) {
        return ResponseEntity.ok(brandService.delete(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> updateBrand(@PathVariable int id, @RequestBody CreateBlindboxRequest createBlindboxRequest) {
        return ResponseEntity.ok(brandService.updateBlindbox(id, createBlindboxRequest));
    }
}
