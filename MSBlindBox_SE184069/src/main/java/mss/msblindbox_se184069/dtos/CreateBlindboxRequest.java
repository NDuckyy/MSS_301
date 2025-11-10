package mss.msblindbox_se184069.dtos;

import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mss.msblindbox_se184069.pojos.BlindBoxCategories;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateBlindboxRequest {

    @Size(min = 11, message = "Name must be at least 11 characters long")
    private String name;
    private int category;
    private int brandId;
    private String rarity;
    private Double price;

    @Max(value = 100, message = "Stock cannot be more than 100")
    @Min(value = 1, message = "Stock must be at least 1")
    private int stock;
}
