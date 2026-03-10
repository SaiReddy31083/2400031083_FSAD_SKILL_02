package klu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import klu.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{

}