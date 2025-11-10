package mss.msblindbox_se184069.configs;

import mss.msblindbox_se184069.pojos.BlindBoxCategories;
import mss.msblindbox_se184069.pojos.BlindBoxes;
import mss.msblindbox_se184069.repositories.BlindBoxCategoriesRepository;
import mss.msblindbox_se184069.repositories.BlindBoxRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final BlindBoxCategoriesRepository categoryRepo;
    private final BlindBoxRepository boxRepo;

    public DataInitializer(BlindBoxCategoriesRepository categoryRepo,
                           BlindBoxRepository boxRepo) {
        this.categoryRepo = categoryRepo;
        this.boxRepo = boxRepo;
    }

    @Override
    public void run(String... args) {
        if (categoryRepo.count() == 0) {
            BlindBoxCategories cat1 = new BlindBoxCategories( "Anime", "Blind box theo chủ đề anime", "Rare", "200k-500k");
            BlindBoxCategories cat2 = new BlindBoxCategories("Game", "Nhân vật game nổi tiếng", "Common", "100k-300k");
            BlindBoxCategories cat3 = new BlindBoxCategories("Movie", "Nhân vật phim bom tấn", "Legendary", "300k-800k");

            categoryRepo.saveAll(List.of(cat1, cat2, cat3));
            System.out.println("✅ Đã khởi tạo dữ liệu cho bảng blind_box_categories");
        }

        if (boxRepo.count() == 0) {
            List<BlindBoxCategories> cats = categoryRepo.findAll();

            BlindBoxes box1 = new BlindBoxes("Naruto Figure", cats.get(0), 1, "Rare", 350000.0, new Date(), 50);
            BlindBoxes box2 = new BlindBoxes("Mario Figure", cats.get(1), 2, "Common", 250000.0, new Date(), 80);
            BlindBoxes box3 = new BlindBoxes("Iron Man Figure", cats.get(2), 3, "Legendary", 650000.0, new Date(), 30);

            boxRepo.saveAll(List.of(box1, box2, box3));
            System.out.println("✅ Đã khởi tạo dữ liệu cho bảng blind_boxes");
        }
    }
}
