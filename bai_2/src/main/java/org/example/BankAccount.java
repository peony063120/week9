package org.example;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Lớp đại diện cho một tài khoản ngân hàng.
 * Đã được refactor theo Google Java Style.
 */
public class BankAccount {
    private static final Logger logger = LoggerFactory.getLogger(BankAccount.class);

    private String accountId;
    private double balance;

    public BankAccount(String accountId, double initialBalance) {
        this.accountId = accountId;
        this.balance = initialBalance;
        logger.info("Tài khoản mới được tạo: ID={}, Số dư ban đầu={}", accountId, initialBalance);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            logger.warn("Cảnh báo: Thử nạp số tiền không hợp lệ: {} vào tài khoản {}", amount, accountId);
            return;
        }
        balance += amount;
        logger.info("Nạp tiền thành công: +{}, Số dư mới={}", amount, balance);
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            logger.error("Lỗi giao dịch: Rút tiền vượt quá số dư. Thử rút: {}, Hiện có: {}", amount, balance);
            throw new IllegalArgumentException("Insufficient funds");
        }
        balance -= amount;
        logger.debug("Giao dịch rút tiền hoàn tất cho ID: {}. Số dư còn lại: {}", accountId, balance);
    }
}