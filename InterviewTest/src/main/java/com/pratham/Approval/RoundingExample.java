package com.pratham.Approval;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class RoundingExample {
    public static void main(String[] args) {

        BigDecimal value = new BigDecimal("1.4344");

        System.out.println(value.setScale(4, RoundingMode.UP));        // 12.35
        System.out.println(value.setScale(4, RoundingMode.DOWN));      // 12.34
        System.out.println(value.setScale(4, RoundingMode.HALF_UP));   // 12.35
        System.out.println(value.setScale(4, RoundingMode.HALF_DOWN)); // 12.34
        System.out.println(value.setScale(4, RoundingMode.HALF_EVEN)); // 12.35
    }
}