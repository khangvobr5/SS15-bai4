package com.bt.bt3ss15.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public String applyDiscount(String categoryName, double discountPercentage) {

        if(discountPercentage < 0 || discountPercentage > 100) {
            throw new IllegalArgumentException("Giá trị giảm giá không hợp lệ!");
        }

        long count = productRepository.countByCategoryAndStatus(categoryName, "ACTIVE");
        if(count == 0) {
            return "Không tìm thấy sản phẩm nào để cập nhật";
        }

        int updated = productRepository.updatePriceByCategory(categoryName, discountPercentage);

        return "Đã cập nhật giá " + updated + " sản phẩm trong danh mục " + categoryName;
    }
}