package com.bai1;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;
public class ShippingFeeCalculatorTest {
    private final ShippingFeeCalculator calculator = new ShippingFeeCalculator();
    @Test
    void shouldCalculateFeeForWeightLessThanOneKg(){
        double fee = calculator.calculateFee(1,5);
        assertThat(fee).isEqualTo(50000);
    }
    @Test
    void shouldCalculateFeeForIntegerWeight() {

        double fee = calculator.calculateFee(3, 20);

        assertThat(fee).isEqualTo(170000);
    }

    @Test
    void shouldCalculateFeeForDecimalWeight() {

        double fee = calculator.calculateFee(2.3, 60);

        assertThat(fee).isEqualTo(340000);
    }

    @Test
    void shouldCalculateFeeAtDistance10Km() {

        double fee = calculator.calculateFee(1, 10);

        assertThat(fee).isEqualTo(100000);
    }

    @Test
    void shouldCalculateFeeAtDistance50Km() {

        double fee = calculator.calculateFee(1, 50);

        assertThat(fee).isEqualTo(300000);
    }

    @Test
    void shouldThrowExceptionWhenWeightIsZero() {

        assertThatThrownBy(
                () -> calculator.calculateFee(0, 10)
        ).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void shouldThrowExceptionWhenDistanceIsZero() {

        assertThatThrownBy(
                () -> calculator.calculateFee(1, 0)
        ).isInstanceOf(IllegalArgumentException.class);
    }
}
