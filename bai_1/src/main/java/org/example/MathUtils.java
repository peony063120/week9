package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MathUtils {
    // Khởi tạo Logger của Logback thông qua giao diện SLF4J
    private static final Logger logger = LoggerFactory.getLogger(MathUtils.class);

    public int add(int a, int b) {
        logger.info("Đang thực hiện phép cộng: {} + {}", a, b);
        return a + b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            logger.error("Lỗi: Chia cho số không với tham số a={}", a);
            throw new ArithmeticException("Cannot divide by zero");
        }
        logger.debug("Đang thực hiện phép chia: {} / {}", a, b);
        return a / b;
    }

    public boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        logger.info("Số {} được xác định là số nguyên tố", n);
        return true;
    }
}