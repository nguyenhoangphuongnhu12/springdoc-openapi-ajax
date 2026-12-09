package vn.iostar.Controller.graphql;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import vn.iostar.entity.Category;
import vn.iostar.entity.Product;
import vn.iostar.model.GraphQLModels.*;
import vn.iostar.service.ICategoryService;
import vn.iostar.service.IProductService;

@Controller
public class GraphQLController {

    @Autowired
    private IProductService productService;

    @Autowired
    private ICategoryService categoryService;

    // ==================== QUERIES ====================

    @QueryMapping
    public List<Product> productsSortedByPrice() {
        return productService.findAllOrderByPriceAsc();
    }

    @QueryMapping
    public List<Product> productsByCategory(@Argument Long categoryId) {
        return productService.findByCategoryId(categoryId);
    }

    @QueryMapping
    public List<Category> allCategories() {
        return categoryService.findAll();
    }

    @QueryMapping
    public CategoryPage categoriesPage(@Argument String keyword, @Argument Integer page, @Argument Integer size) {
        int p = (page != null) ? page : 0;
        int s = (size != null) ? size : 5;
        Page<Category> result = categoryService.searchCategories(keyword, PageRequest.of(p, s, Sort.by("categoryId").descending()));
        return new CategoryPage(result.getContent(), result.getTotalPages(), result.getTotalElements(), result.getNumber());
    }

    @QueryMapping
    public ProductPage productsPage(@Argument String keyword, @Argument Integer page, @Argument Integer size) {
        int p = (page != null) ? page : 0;
        int s = (size != null) ? size : 5;
        Page<Product> result = productService.searchProducts(keyword, PageRequest.of(p, s, Sort.by("productId").descending()));
        return new ProductPage(result.getContent(), result.getTotalPages(), result.getTotalElements(), result.getNumber());
    }

    // ==================== MUTATIONS (CATEGORY) ====================

    @MutationMapping
    public Category createCategory(@Argument CategoryInput input) {
        Category c = new Category();
        c.setCategoryName(input.getCategoryName());
        c.setIcon((input.getIcon() != null && !input.getIcon().isEmpty()) ? input.getIcon() : "default.png");
        return categoryService.save(c);
    }

    @MutationMapping
    public Category updateCategory(@Argument Long id, @Argument CategoryInput input) {
        Optional<Category> opt = categoryService.findById(id);
        if (opt.isEmpty()) return null;
        Category c = opt.get();
        c.setCategoryName(input.getCategoryName());
        if (input.getIcon() != null && !input.getIcon().isEmpty()) {
            c.setIcon(input.getIcon());
        }
        return categoryService.save(c);
    }

    @MutationMapping
    public Boolean deleteCategory(@Argument Long id) {
        if (categoryService.findById(id).isEmpty()) return false;
        categoryService.deleteById(id);
        return true;
    }

    // ==================== MUTATIONS (PRODUCT) ====================

    @MutationMapping
    public Product createProduct(@Argument ProductInput input) {
        Optional<Category> optCat = categoryService.findById(input.getCategoryId());
        if (optCat.isEmpty()) throw new RuntimeException("Category không tồn tại");

        Product p = new Product();
        p.setProductName(input.getProductName());
        p.setQuantity(input.getQuantity());
        p.setUnitPrice(input.getUnitPrice());
        p.setImages((input.getImages() != null && !input.getImages().isEmpty()) ? input.getImages() : "default.png");
        p.setDescription((input.getDescription() != null && !input.getDescription().isEmpty()) ? input.getDescription() : "Đang cập nhật");
        p.setDiscount(input.getDiscount());
        p.setStatus(input.getStatus());
        p.setCreateDate(new Date());
        p.setCategory(optCat.get());
        return productService.save(p);
    }

    @MutationMapping
    public Product updateProduct(@Argument Long id, @Argument ProductInput input) {
        Optional<Product> optProd = productService.findById(id);
        Optional<Category> optCat = categoryService.findById(input.getCategoryId());
        if (optProd.isEmpty() || optCat.isEmpty()) return null;

        Product p = optProd.get();
        p.setProductName(input.getProductName());
        p.setQuantity(input.getQuantity());
        p.setUnitPrice(input.getUnitPrice());
        if (input.getImages() != null && !input.getImages().isEmpty()) {
            p.setImages(input.getImages());
        }
        p.setDescription(input.getDescription());
        p.setDiscount(input.getDiscount());
        p.setStatus(input.getStatus());
        p.setCategory(optCat.get());
        return productService.save(p);
    }

    @MutationMapping
    public Boolean deleteProduct(@Argument Long id) {
        if (productService.findById(id).isEmpty()) return false;
        productService.deleteById(id);
        return true;
    }
}