package mss.msbrand_se184069.repositories;

import mss.msbrand_se184069.pojos.BlindBoxes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BlindBoxRepository extends JpaRepository<BlindBoxes, Integer> {
}
