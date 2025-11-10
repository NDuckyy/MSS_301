package mss.msbrand_se184069.services;

import mss.msbrand_se184069.dtos.ApiResponse;
import mss.msbrand_se184069.dtos.CreateBlindboxRequest;
import mss.msbrand_se184069.pojos.BlindBoxes;
import org.springframework.web.bind.annotation.PathVariable;

public interface BrandService {
    ApiResponse<String> delete(@PathVariable int id);

    ApiResponse<String> addBlindbox(CreateBlindboxRequest blindbox);

    ApiResponse<String> updateBlindbox(int id, CreateBlindboxRequest blindbox);

}
