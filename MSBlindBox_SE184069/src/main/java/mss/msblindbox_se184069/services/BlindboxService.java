package mss.msblindbox_se184069.services;

import mss.msblindbox_se184069.dtos.ApiResponse;
import mss.msblindbox_se184069.dtos.CreateBlindboxRequest;
import mss.msblindbox_se184069.pojos.BlindBoxes;

import java.util.List;

public interface BlindboxService {
    ApiResponse<List<BlindBoxes>> getAllBlindboxes();

    ApiResponse<String> deleteBlindbox (int id);

    ApiResponse<String> addBlindbox(CreateBlindboxRequest blindbox);

    ApiResponse<String> updateBlindbox(int id, CreateBlindboxRequest blindbox);

    ApiResponse<BlindBoxes> getBlindboxById(int id);
}

