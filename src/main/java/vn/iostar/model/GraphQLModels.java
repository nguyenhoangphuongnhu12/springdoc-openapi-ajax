package vn.iostar.model;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.iostar.entity.Category;
import vn.iostar.entity.Product;

public class GraphQLModels {

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class CategoryPage {
        private List<Category> content;
        private int totalPages;
        private long totalElements;
        private int number;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class ProductPage {
        private List<Product> content;
        private int totalPages;
        private long totalElements;
        private int number;
    }

    @Data
    public static class CategoryInput {
        private String categoryName;
        private String icon;
    }

    @Data
    public static class ProductInput {
        private String productName;
        private int quantity;
        private double unitPrice;
        private String images;
        private String description;
        private double discount;
        private short status;
        private Long categoryId;
    }
}