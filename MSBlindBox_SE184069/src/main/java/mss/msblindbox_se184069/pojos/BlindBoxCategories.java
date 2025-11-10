package mss.msblindbox_se184069.pojos;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "blind_box_categories")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BlindBoxCategories {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "category_id")
    private int id;

    @Column(name = "category_name")
    private String categoryName;

    @Column(name = "description")
    private String description;

    @Column(name = "rarity_level")
    private String rarityLevel;

    @Column(name = "price_range")
    private String priceRange;

    public BlindBoxCategories(String categoryName, String description, String rarityLevel, String priceRange) {
        this.categoryName = categoryName;
        this.description = description;
        this.rarityLevel = rarityLevel;
        this.priceRange = priceRange;
    }
}

