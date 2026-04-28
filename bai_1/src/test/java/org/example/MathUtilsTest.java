package org.example;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Kiểm thử các hàm tiện ích toán học")
class MathUtilsTest {

    private MathUtils mathUtils;

    @BeforeEach
    void setUp() {
        mathUtils = new MathUtils();
    }

    @Test
    @DisplayName("Test phép cộng cơ bản")
    void testAdd() {
        assertEquals(10, mathUtils.add(7, 3), "7 + 3 phải bằng 10");
    }

    @Test
    @DisplayName("Test phép chia và xử lý ngoại lệ")
    void testDivide() {
        assertAll(
                () -> assertEquals(2, mathUtils.divide(10, 5)),
                () -> assertThrows(ArithmeticException.class, () -> mathUtils.divide(10, 0))
        );
    }

    @Test
    @DisplayName("Test kiểm tra số nguyên tố")
    void testIsPrime() {
        assertTrue(mathUtils.isPrime(7));
        assertFalse(mathUtils.isPrime(4));
        assertFalse(mathUtils.isPrime(1));
    }
}