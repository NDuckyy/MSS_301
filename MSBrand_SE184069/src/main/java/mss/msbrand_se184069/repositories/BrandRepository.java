package mss.msbrand_se184069.repositories;

import mss.msbrand_se184069.pojos.Brands;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BrandRepository extends JpaRepository<Brands, Integer> {
}
