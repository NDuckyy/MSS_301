package mss.msblindbox_se184069.repositories;

import mss.msblindbox_se184069.pojos.BlindBoxCategories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BlindBoxCategoriesRepository extends JpaRepository<BlindBoxCategories, Integer> {
}
