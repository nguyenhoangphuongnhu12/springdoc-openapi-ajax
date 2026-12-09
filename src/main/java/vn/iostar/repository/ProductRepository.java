package vn.iostar.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.iostar.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByProductNameContaining(String name);
    Optional<Product> findByProductName(String name);

    // 1. Lấy tất cả product sắp xếp giá từ thấp đến cao
    List<Product> findAllByOrderByUnitPriceAsc();

    // 2. Lấy tất cả product thuộc 01 category
    List<Product> findByCategory_CategoryId(Long categoryId);

    // 3. Tìm kiếm product có phân trang
    Page<Product> findByProductNameContainingIgnoreCase(String keyword, Pageable pageable);
}