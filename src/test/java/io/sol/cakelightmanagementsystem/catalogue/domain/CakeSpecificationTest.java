package io.sol.cakelightmanagementsystem.catalogue.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class CakeSpecificationTest {

    @Test
    @DisplayName("Should successfully create an active cake specification with valid dimensions, flavor, base price, and icing types")
    void shouldCreateValidCakeSpecification() {
        CakeSpecification spec = CakeSpecification.builder()
                .name("Standard 8-Inch Round Vanilla")
                .shape(CakeShape.ROUND)
                .dimension("8-inch")
                .tierCount(1)
                .baseFlavor("Vanilla")
                .basePriceUgx(new BigDecimal("30000"))
                .supportedIcingTypes(Set.of(IcingType.ROYAL_ICING, IcingType.BUTTERCREAM, IcingType.FONDANT))
                .active(true)
                .build();

        assertNotNull(spec);
        assertEquals("Standard 8-Inch Round Vanilla", spec.getName());
        assertEquals(CakeShape.ROUND, spec.getShape());
        assertEquals("8-inch", spec.getDimension());
        assertEquals(new BigDecimal("30000"), spec.getBasePriceUgx());
        assertTrue(spec.isActive());
        assertEquals(3, spec.getSupportedIcingTypes().size());
    }

    @Test
    @DisplayName("Should throw exception when base price is zero or negative")
    void shouldRejectZeroOrNegativeBasePrice() {
        assertThrows(IllegalArgumentException.class, () ->
                CakeSpecification.builder()
                        .name("Invalid 10-Inch Cake")
                        .shape(CakeShape.ROUND)
                        .dimension("10-inch")
                        .tierCount(1)
                        .baseFlavor("Chocolate")
                        .basePriceUgx(BigDecimal.ZERO)
                        .supportedIcingTypes(Set.of(IcingType.BUTTERCREAM))
                        .active(true)
                        .build()
        );

        assertThrows(IllegalArgumentException.class, () ->
                CakeSpecification.builder()
                        .name("Invalid 10-Inch Cake")
                        .shape(CakeShape.ROUND)
                        .dimension("10-inch")
                        .tierCount(1)
                        .baseFlavor("Chocolate")
                        .basePriceUgx(new BigDecimal("-5000"))
                        .supportedIcingTypes(Set.of(IcingType.BUTTERCREAM))
                        .active(true)
                        .build()
        );
    }

    @Test
    @DisplayName("Should throw exception when name, dimension, or flavor is blank")
    void shouldRejectBlankRequiredFields() {
        assertThrows(IllegalArgumentException.class, () ->
                CakeSpecification.builder()
                        .name(" ")
                        .shape(CakeShape.ROUND)
                        .dimension("8-inch")
                        .tierCount(1)
                        .baseFlavor("Vanilla")
                        .basePriceUgx(new BigDecimal("30000"))
                        .supportedIcingTypes(Set.of(IcingType.BUTTERCREAM))
                        .active(true)
                        .build()
        );
    }

    @Test
    @DisplayName("Should deactivate specification properly")
    void shouldDeactivateSpecification() {
        CakeSpecification spec = CakeSpecification.builder()
                .name("Standard 10-Inch Round Chocolate")
                .shape(CakeShape.ROUND)
                .dimension("10-inch")
                .tierCount(1)
                .baseFlavor("Chocolate")
                .basePriceUgx(new BigDecimal("50000"))
                .supportedIcingTypes(Set.of(IcingType.BUTTERCREAM))
                .active(true)
                .build();

        spec.deactivate();
        assertFalse(spec.isActive());
    }

    @Test
    @DisplayName("Distinct unsaved specifications should not compare equal")
    void shouldNotTreatUnsavedSpecificationsAsEqual() {
        CakeSpecification first = validSpecification();
        CakeSpecification second = validSpecification();

        assertNotEquals(first, second);
        assertEquals(first, first);
    }

    private CakeSpecification validSpecification() {
        return CakeSpecification.builder()
                .name("Standard 8-Inch Round Vanilla")
                .shape(CakeShape.ROUND)
                .dimension("8-inch")
                .tierCount(1)
                .baseFlavor("Vanilla")
                .basePriceUgx(new BigDecimal("30000"))
                .supportedIcingTypes(Set.of(IcingType.BUTTERCREAM))
                .active(true)
                .build();
    }
}
