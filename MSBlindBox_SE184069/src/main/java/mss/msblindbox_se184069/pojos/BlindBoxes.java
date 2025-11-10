package mss.msblindbox_se184069.pojos;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Entity
@Table(name = "blind_boxes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BlindBoxes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "blind_box_id")
    private int id;

    @Column(name = "name")
    private String name;

    @ManyToOne
    @JoinColumn(name = "category_id", referencedColumnName = "category_id")
    private BlindBoxCategories category;

    @Column(name = "brand_id")
    private int brandId;

    @Column(name = "rarity")
    private String rarity;

    @Column(name = "price")
    private Double price;

    @Column(name = "release_date")
    private Date releaseDate;

    @Column(name = "stock")
    private int stock;

    public BlindBoxes(String name, BlindBoxCategories category, int brandId, String rarity, Double price, Date releaseDate, int stock) {
        this.name = name;
        this.category = category;
        this.brandId = brandId;
        this.rarity = rarity;
        this.price = price;
        this.releaseDate = releaseDate;
        this.stock = stock;
    }
}
