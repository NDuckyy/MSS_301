package mss.msbrand_se184069.pojos;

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
    @Column(name = "blind_box_id")
    private int id;

    @Column(name = "name")
    private String name;

    @Column(name = "category_id")
    private int category;

    @ManyToOne
    @JoinColumn(name = "brand_id", referencedColumnName = "brand_id")
    private Brands brand;

    @Column(name = "rarity")
    private String rarity;

    @Column(name = "price")
    private Double price;

    @Column(name = "release_date")
    private Date releaseDate;

    @Column(name = "stock")
    private int stock;
}

