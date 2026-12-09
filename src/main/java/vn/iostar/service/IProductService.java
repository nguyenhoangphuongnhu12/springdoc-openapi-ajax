package vn.iostar.service;

import java.util.List;
import java.util.Optional;
import vn.iostar.entity.Product;

public interface IProductService {
    List<Product> findAll();
    Optional<Product> findById(Long id);
    <S extends Product> S save(S entity);
    void deleteById(Long id);
    void delete(Product entity);
    Optional<Product> findByProductName(String name);
    List<Product> findByProductNameContaining(String name);
    List<Product> findAllOrderByPriceAsc();
    List<Product> findByCategoryId(Long categoryId);
    org.springframework.data.domain.Page<Product> searchProducts(String keyword, org.springframework.data.domain.Pageable pageable);
}