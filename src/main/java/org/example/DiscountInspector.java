package org.example;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

public class DiscountInspector {
    private static final Logger logger = LoggerFactory.getLogger(DiscountInspector.class);
    public double calculateDiscount(double price, String memberType) {
        logger.info("Bắt đầu tính chiết khấu cho loại: {}, mức giá: {}", memberType, price);
        if (price < 0) {
            logger.error("Lỗi: Gía trị đơn hàng âm: ({})", price);
            throw new  IllegalArgumentException("Price can not be negative.");
        }
        double discount;
        if ("GUEST".equals(memberType)) {
            discount = 0;
        } else if ("MEMBER".equals(memberType)) {
            discount = (price < 100) ? 0.05 : 0.10;
        } else if ("VIP".equals(memberType)) {
            discount = (price < 100) ? 0.15 : 0.20;
        } else {
            logger.warn("Loại thành viên không xác định: ({})", memberType);
            throw new IllegalArgumentException("Invalid member type");
        }
        logger.info("Mức chiết khấu áp dụng: {}%", (discount * 100));
        return discount;
    }
}
