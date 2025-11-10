package mss.msblindbox_se184069.controllers;

import jakarta.validation.Valid;
import mss.msblindbox_se184069.dtos.ApiResponse;
import mss.msblindbox_se184069.dtos.CreateBlindboxRequest;
import mss.msblindbox_se184069.pojos.BlindBoxes;
import mss.msblindbox_se184069.services.BlindboxService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/blindbox")
public class BlindBoxController {
    @Autowired
    private BlindboxService blindboxService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<BlindBoxes>>> getAllBlindboxes() {
        return ResponseEntity.ok(blindboxService.getAllBlindboxes());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteBlindbox(@PathVariable("id") int id) {
        return ResponseEntity.ok(blindboxService.deleteBlindbox(id));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<String>> createBlindbox(@RequestBody @Valid CreateBlindboxRequest blindbox) {
        return ResponseEntity.ok(blindboxService.addBlindbox(blindbox));
    }
    @PutMapping("{id}")
    public ResponseEntity<ApiResponse<String>> updateBlindbox(@PathVariable int id, @RequestBody @Valid CreateBlindboxRequest blindbox) {
        return ResponseEntity.ok(blindboxService.updateBlindbox(id, blindbox));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BlindBoxes>> getBlindboxById(@PathVariable("id") int id) {
        return ResponseEntity.ok(blindboxService.getBlindboxById(id));
    }
}
