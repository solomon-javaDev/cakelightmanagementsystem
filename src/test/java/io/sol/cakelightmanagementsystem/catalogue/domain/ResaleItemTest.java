package io.sol.cakelightmanagementsystem.catalogue.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ResaleItemTest {

    @Test
    @DisplayName("Should successfully create a resale item with positive price and non-negative stock")
    void shouldCreateValidResaleItem() {
        ResaleItem item = ResaleItem.builder()
                .name("Birthday Candle Number 5")
                .sku("CNDL-NUM-5")
                .costPriceUgx(new BigDecimal("1500"))
                .sellingPriceUgx(new BigDecimal("3000"))
                .stockQuantity(25)
                .active(true)
                .build();

        assertNotNull(item);
        assertEquals("Birthday Candle Number 5", item.getName());
        assertEquals("CNDL-NUM-5", item.getSku());
        assertEquals(new BigDecimal("3000"), item.getSellingPriceUgx());
        assertEquals(25, item.getStockQuantity());
        assertTrue(item.isActive());
    }

    @Test
    @DisplayName("Should reject zero or negative selling price")
    void shouldRejectInvalidSellingPrice() {
        assertThrows(IllegalArgumentException.class, () ->
                ResaleItem.builder()
                        .name("Party Popper")
                        .sellingPriceUgx(BigDecimal.ZERO)
                        .stockQuantity(10)
                        .active(true)
                        .build()
        );

        assertThrows(IllegalArgumentException.class, () ->
                ResaleItem.builder()
                        .name("Party Popper")
                        .sellingPriceUgx(new BigDecimal("-1000"))
                        .stockQuantity(10)
                        .active(true)
                        .build()
        );
    }

    @Test
    @DisplayName("Should reject negative stock quantity")
    void shouldRejectNegativeStock() {
        assertThrows(IllegalArgumentException.class, () ->
                ResaleItem.builder()
                        .name("Sparklers Pack")
                        .sellingPriceUgx(new BigDecimal("5000"))
                        .stockQuantity(-1)
                        .active(true)
                        .build()
        );
    }

    @Test
    @DisplayName("Should support stock reduction and addition with exact unit tracking")
    void shouldUpdateStockQuantityAccurately() {
        ResaleItem item = ResaleItem.builder()
                .name("Party Popper")
                .sellingPriceUgx(new BigDecimal("5000"))
                .stockQuantity(10)
                .active(true)
                .build();

        item.decreaseStock(3);
        assertEquals(7, item.getStockQuantity());

        item.increaseStock(5);
        assertEquals(12, item.getStockQuantity());

        assertThrows(IllegalArgumentException.class, () -> item.decreaseStock(15));
    }

    @Test
    @DisplayName("Distinct unsaved resale items should not compare equal")
    void shouldNotTreatUnsavedItemsAsEqual() {
        ResaleItem first = validItem();
        ResaleItem second = validItem();

        assertNotEquals(first, second);
        assertEquals(first, first);
    }

    private ResaleItem validItem() {
        return ResaleItem.builder()
                .name("Birthday Candle")
                .sellingPriceUgx(new BigDecimal("2000"))
                .stockQuantity(5)
                .active(true)
                .build();
    }
}
