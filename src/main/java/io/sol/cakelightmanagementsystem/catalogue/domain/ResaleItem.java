package io.sol.cakelightmanagementsystem.catalogue.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.hibernate.Hibernate;

import java.math.BigDecimal;

/**
 * Represents a non-bakery-manufactured product that the business purchases
 * and resells, such as candles, cake toppers, or party accessories.
 *
 * <p>Unlike {@link CakeSpecification}, a resale item also tracks the quantity
 * currently held in stock.</p>
 */
@Entity
@Table(name = "resale_items")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ResaleItem {

    /** Database-generated primary key identifying this resale catalogue item. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Human-readable name of the item displayed in the product catalogue. */
    @NotBlank
    @Column(nullable = false)
    private String name;

    /**
     * Optional Stock Keeping Unit (SKU), an internal code used to distinguish
     * this inventory item or variant from other items.
     */
    @Column(unique = true)
    private String sku;

    /** Purchase cost per unit in UGX, used for cost and profit calculations. */
    @Column(name = "cost_price_ugx", precision = 12, scale = 2)
    private BigDecimal costPriceUgx;

    /** Selling price per unit in UGX; must be greater than zero. */
    @NotNull
    @DecimalMin(value = "0.01", message = "Selling price must be greater than zero")
    @Column(name = "selling_price_ugx", nullable = false, precision = 12, scale = 2)
    private BigDecimal sellingPriceUgx;

    /** Number of units currently available in inventory; cannot be negative. */
    @Min(value = 0, message = "Stock quantity cannot be negative")
    @Column(name = "stock_quantity", nullable = false)
    private int stockQuantity;

    /** Indicates whether this item is currently available for sale. */
    @Column(nullable = false)
    private boolean active;

    /**
     * Creates a resale item and validates its required values.
     *
     * @param id database identifier; normally {@code null} for a new record
     * @param name item name; must not be blank
     * @param sku optional internal stock keeping unit
     * @param costPriceUgx purchase cost per unit in UGX; may be {@code null}
     * @param sellingPriceUgx positive selling price per unit in UGX
     * @param stockQuantity initial stock count; defaults to zero when {@code null}
     * @param active whether the item is available; defaults to {@code true}
     * @throws IllegalArgumentException if the name is blank, selling price is
     *                                  not positive, or stock quantity is negative
     */
    @Builder
    public ResaleItem(Long id, String name, String sku, BigDecimal costPriceUgx,
                      BigDecimal sellingPriceUgx, Integer stockQuantity, Boolean active) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Resale item name cannot be blank");
        }
        if (sellingPriceUgx == null || sellingPriceUgx.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Selling price must be strictly greater than zero");
        }
        int initialStock = stockQuantity != null ? stockQuantity : 0;
        if (initialStock < 0) {
            throw new IllegalArgumentException("Stock quantity cannot be negative");
        }

        this.id = id;
        this.name = name.trim();
        this.sku = sku != null ? sku.trim() : null;
        this.costPriceUgx = costPriceUgx;
        this.sellingPriceUgx = sellingPriceUgx;
        this.stockQuantity = initialStock;
        this.active = active != null ? active : true;
    }

    /**
     * Adds units to the current inventory count.
     *
     * @param amount number of units to add; must be greater than zero
     * @throws IllegalArgumentException if {@code amount} is not positive
     */
    public void increaseStock(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount to increase must be strictly positive");
        }
        this.stockQuantity += amount;
    }

    /**
     * Removes units from the current inventory count.
     *
     * @param amount number of units to remove; must be greater than zero
     * @throws IllegalArgumentException if {@code amount} is not positive or
     *                                  exceeds the available stock
     */
    public void decreaseStock(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount to decrease must be strictly positive");
        }
        if (this.stockQuantity < amount) {
            throw new IllegalArgumentException("Insufficient stock for item: " + name);
        }
        this.stockQuantity -= amount;
    }

    /** Marks this resale item as unavailable for future sale. */
    public void deactivate() {
        this.active = false;
    }

    /** Marks this resale item as available for sale. */
    public void activate() {
        this.active = true;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || Hibernate.getClass(this) != Hibernate.getClass(other)) {
            return false;
        }
        ResaleItem that = (ResaleItem) other;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return Hibernate.getClass(this).hashCode();
    }
}
