package vn.iostar.Controller.api;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import vn.iostar.entity.Category;
import vn.iostar.entity.Product;
import vn.iostar.model.Response;
import vn.iostar.service.ICategoryService;
import vn.iostar.service.IProductService;
import vn.iostar.service.IStorageService;

@RestController
@RequestMapping(path = "/api/product")
public class ProductAPIController {

    @Autowired
    private IProductService productService;

    @Autowired
    private ICategoryService categoryService;

    @Autowired
    private IStorageService storageService;

    @GetMapping
    public ResponseEntity<?> getAllProduct() {
        return new ResponseEntity<Response>(new Response(true, "Thành công", productService.findAll()), HttpStatus.OK);
    }

    @PostMapping(path = "/getProduct")
    public ResponseEntity<?> getProduct(@Validated @RequestParam("id") Long id) {
        Optional<Product> product = productService.findById(id);
        if (product.isPresent()) {
            return new ResponseEntity<Response>(new Response(true, "Thành công", product.get()), HttpStatus.OK);
        } else {
            return new ResponseEntity<Response>(new Response(false, "Thất bại", null), HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping(path = "/addProduct", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> addProduct(
            @Validated @RequestParam("productName") String productName,
            @Validated @RequestParam("quantity") int quantity,
            @Validated @RequestParam("unitPrice") double unitPrice,
            @RequestParam(value = "description", required = false, defaultValue = "") String description,
            @RequestParam(value = "discount", required = false, defaultValue = "0") double discount,
            @RequestParam(value = "status", required = false, defaultValue = "1") short status,
            @Validated @RequestParam("categoryId") Long categoryId,
            @RequestPart(value = "images", required = false) MultipartFile images) {

        Optional<Category> optCategory = categoryService.findById(categoryId);
        if (optCategory.isEmpty()) {
            return new ResponseEntity<Response>(new Response(false, "Category không tồn tại", null), HttpStatus.BAD_REQUEST);
        }

        Product product = new Product();
        if (images != null && !images.isEmpty()) {
            String uuid = UUID.randomUUID().toString();
            product.setImages(storageService.getSorageFilename(images, uuid));
            storageService.store(images, product.getImages());
        }

        product.setProductName(productName);
        product.setQuantity(quantity);
        product.setUnitPrice(unitPrice);
        product.setDescription(description);
        product.setDiscount(discount);
        product.setStatus(status);
        product.setCreateDate(new Date());
        product.setCategory(optCategory.get());

        productService.save(product);
        return new ResponseEntity<Response>(new Response(true, "Thêm sản phẩm thành công", product), HttpStatus.OK);
    }

    @PutMapping(path = "/updateProduct", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> updateProduct(
            @Validated @RequestParam("productId") Long productId,
            @Validated @RequestParam("productName") String productName,
            @Validated @RequestParam("quantity") int quantity,
            @Validated @RequestParam("unitPrice") double unitPrice,
            @RequestParam(value = "description", required = false, defaultValue = "") String description,
            @RequestParam(value = "discount", required = false, defaultValue = "0") double discount,
            @RequestParam(value = "status", required = false, defaultValue = "1") short status,
            @Validated @RequestParam("categoryId") Long categoryId,
            @RequestPart(value = "images", required = false) MultipartFile images) {

        Optional<Product> optProduct = productService.findById(productId);
        if (optProduct.isEmpty()) {
            return new ResponseEntity<Response>(new Response(false, "Không tìm thấy Product", null), HttpStatus.BAD_REQUEST);
        }

        Optional<Category> optCategory = categoryService.findById(categoryId);
        if (optCategory.isEmpty()) {
            return new ResponseEntity<Response>(new Response(false, "Category không tồn tại", null), HttpStatus.BAD_REQUEST);
        }

        Product product = optProduct.get();
        if (images != null && !images.isEmpty()) {
            String uuid = UUID.randomUUID().toString();
            product.setImages(storageService.getSorageFilename(images, uuid));
            storageService.store(images, product.getImages());
        }

        product.setProductName(productName);
        product.setQuantity(quantity);
        product.setUnitPrice(unitPrice);
        product.setDescription(description);
        product.setDiscount(discount);
        product.setStatus(status);
        product.setCategory(optCategory.get());

        productService.save(product);
        return new ResponseEntity<Response>(new Response(true, "Cập nhật sản phẩm thành công", product), HttpStatus.OK);
    }

    @DeleteMapping(path = "/deleteProduct")
    public ResponseEntity<?> deleteProduct(@Validated @RequestParam("productId") Long productId) {
        Optional<Product> optProduct = productService.findById(productId);
        if (optProduct.isEmpty()) {
            return new ResponseEntity<Response>(new Response(false, "Không tìm thấy Product", null), HttpStatus.BAD_REQUEST);
        }
        productService.delete(optProduct.get());
        return new ResponseEntity<Response>(new Response(true, "Xóa sản phẩm thành công", optProduct.get()), HttpStatus.OK);
    }
}