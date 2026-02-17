package task3;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class DiscountPolicyTest {

    @ParameterizedTest
    @CsvSource({
            "200.00, 25.0, 150.00",
            "50.50, 0.0, 50.50",
            "99.99, 100.0, 0.00",
            "10.00, 50.0, 5.00"
    })
    void percentDiscountCalculates(double price, double percent, double expected) {
        // Використовуємо інтерфейс напряму
        DiscountPolicy policy = new PercentDiscountPolicy(percent);
        Money result = policy.apply(Money.ofDollars(price));
        assertEquals(Money.ofDollars(expected), result);
    }

    @ParameterizedTest
    @ValueSource(doubles = {-10.0, 120.0})
    void percentDiscountRejectsInvalidValues(double percent) {
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscountPolicy(percent));
    }

    @ParameterizedTest
    @CsvSource({
            "1.00, 1.0",
            "500.00, 99.0",
            "123.45, 50.0",
            "10000.00, 5.0"
    })
    void percentDiscountRespectsContract(double price, double percent) {
        DiscountPolicy policy = new PercentDiscountPolicy(percent);
        Money base = Money.ofDollars(price);
        Money result = policy.apply(base);
        assertTrue(result.cents() >= 0);
        assertTrue(result.cents() <= base.cents());
    }

    @ParameterizedTest
    @CsvSource({
            "0.00",
            "100.00",
            "999999.99"
    })
    void noDiscountRespectsContract(double price) {
        DiscountPolicy policy = new PercentDiscountPolicy.NoDiscountPolicy();
        Money base = Money.ofDollars(price);
        Money result = policy.apply(base);
        assertEquals(base, result);
    }
}