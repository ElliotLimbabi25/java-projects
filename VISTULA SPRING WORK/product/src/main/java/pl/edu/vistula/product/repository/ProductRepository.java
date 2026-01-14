package pl.edu.vistula.product.repository;

import pl.edu.vistula.product.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

}