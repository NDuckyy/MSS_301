package mss.msbrand_se184069.configs;

import mss.msbrand_se184069.pojos.BlindBoxes;
import mss.msbrand_se184069.pojos.Brands;
import mss.msbrand_se184069.repositories.BlindBoxRepository;
import mss.msbrand_se184069.repositories.BrandRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final BrandRepository brandsRepo;
    private final BlindBoxRepository boxRepo;

    public DataInitializer(BrandRepository brandsRepo, BlindBoxRepository boxRepo) {
        this.brandsRepo = brandsRepo;
        this.boxRepo = boxRepo;
    }

    @Override
    public void run(String... args) {
        if (brandsRepo.count() == 0) {
            Brands brand1 = new Brands(0, "Bandai", "Japan");
            Brands brand2 = new Brands(0, "Funko", "USA");
            Brands brand3 = new Brands(0, "LEGO", "Denmark");

            brandsRepo.saveAll(List.of(brand1, brand2, brand3));
            System.out.println("✅ Đã khởi tạo dữ liệu cho bảng brands");
        }

        if (boxRepo.count() == 0) {
            List<Brands> cats = brandsRepo.findAll();

            BlindBoxes box1 = new BlindBoxes(1, "Naruto Figure", 1, cats.get(0), "Rare", 350000.0, new Date(), 50);
            BlindBoxes box2 = new BlindBoxes(2, "Mario Figure", 2, cats.get(1), "Common", 250000.0, new Date(), 80);
            BlindBoxes box3 = new BlindBoxes(3, "Iron Man Figure", 3, cats.get(2), "Legendary", 650000.0, new Date(), 30);

            boxRepo.saveAll(List.of(box1, box2, box3));
            System.out.println("✅ Đã khởi tạo dữ liệu cho bảng blind_boxes");
        }
    }
}
