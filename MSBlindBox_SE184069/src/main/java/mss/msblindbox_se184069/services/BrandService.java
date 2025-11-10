package mss.msblindbox_se184069.services;

import mss.msblindbox_se184069.dtos.ApiResponse;
import mss.msblindbox_se184069.dtos.CreateBlindboxForBrandService;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "brand", url = "${MSBRAND_URL:http://localhost:8083}")
public interface BrandService {
    @DeleteMapping("/brand/{id}")
    ApiResponse<String> delete(@PathVariable int id);

    @PostMapping(value="/brand", consumes="application/json", produces="application/json")
    ApiResponse<String> create(@RequestBody CreateBlindboxForBrandService blindbox);

    @PutMapping(value = "/brand/{id}", consumes="application/json", produces="application/json")
    ApiResponse<String> updateBlindbox(@PathVariable int id, @RequestBody CreateBlindboxForBrandService blindbox);
}
