package vn.iostar.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import vn.iostar.entity.Product;
import vn.iostar.repository.ProductRepository;

@Service
public class ProductServiceImpl implements IProductService {

    @Autowired
    ProductRepository productRepository;

    @Override
    public <S extends Product> S save(S entity) {
        if (entity.getProductId() == null) {
            return productRepository.save(entity);
        } else {
            Optional<Product> opt = findById(entity.getProductId());
            if (opt.isPresent()) {
                if (!StringUtils.hasText(entity.getImages())) {
                    entity.setImages(opt.get().getImages());
                }
            }
            return productRepository.save(entity);
        }
    }

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }

    @Override
    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }

    @Override
    public void delete(Product entity) {
        productRepository.delete(entity);
    }

    @Override
    public Optional<Product> findByProductName(String name) {
        return productRepository.findByProductName(name);
    }

    @Override
    public List<Product> findByProductNameContaining(String name) {
        return productRepository.findByProductNameContaining(name);
    }
    @Override
public List<Product> findAllOrderByPriceAsc() {
    return productRepository.findAllByOrderByUnitPriceAsc();
}

@Override
public List<Product> findByCategoryId(Long categoryId) {
    return productRepository.findByCategory_CategoryId(categoryId);
}

@Override
public org.springframework.data.domain.Page<Product> searchProducts(String keyword, org.springframework.data.domain.Pageable pageable) {
    if (keyword == null || keyword.trim().isEmpty()) {
        return productRepository.findAll(pageable);
    }
    return productRepository.findByProductNameContainingIgnoreCase(keyword.trim(), pageable);
}
}