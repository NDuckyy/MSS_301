package mss.msblindbox_se184069.dtos;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateBlindboxForBrandService {
    private int id;
    private String name;
    private int category;
    private int brandId;
    private String rarity;
    private Double price;
    private Date releaseDate;
    private int stock;
}
