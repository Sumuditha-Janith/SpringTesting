package lk.gdse.springtesting.repo;

import lk.gdse.springtesting.entiy.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends
        JpaRepository<Product,Long> {
}