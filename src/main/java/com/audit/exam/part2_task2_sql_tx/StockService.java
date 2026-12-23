package com.audit.exam.part2_task2_sql_tx;

import com.audit.exam.part2_task1_api.Product;
import com.audit.exam.part2_task1_api.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Bài 2.2: Xử lý Transaction
 *
 * Câu hỏi:
 * Trong hàm updateStockAndNotify(), khi sendNotification() ném ra RuntimeException
 * nhưng bị try-catch bắt lại, thay đổi stock trong DB có được rollback không? Giải thích và sửa lại code cho đúng.
 *
 * Trả lời của bạn:
 * ...
 */
@Service
public class StockService {

    private static final Logger log = LoggerFactory.getLogger(StockService.class);

    private final ProductRepository productRepository;

    public StockService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product getProductOrThrow(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));
    }

    @Transactional
    public void updateStockAndNotify(Long productId, int quantityToDeduct) {
        Product product = getProductOrThrow(productId);
        product.setStock(product.getStock() - quantityToDeduct);
        productRepository.save(product);

        try {
            // khi nem ra RuntimeException co rollback
            sendNotification(productId);
        } catch (RuntimeException ex) {
            log.error("Failed to send notification for product {}", productId, ex);
        }
    }

    private void sendNotification(Long productId) {
        throw new RuntimeException("Notification service unavailable");
    }
}
