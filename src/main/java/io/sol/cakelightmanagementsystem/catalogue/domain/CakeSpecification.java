package io.sol.cakelightmanagementsystem.catalogue.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.hibernate.Hibernate;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

/**
 * Represents a reusable cake product definition in the bakery catalogue.
 *
 * <p>A {@code CakeSpecification} describes the standard characteristics and
 * base price of a cake that the bakery offers. It is a catalogue record, not
 * an individual physical cake and not a production batch.</p>
 *
 * <p>For example, an order for 25 identical 8-inch round vanilla cakes should
 * normally reference one cake specification and store a quantity of 25 on the
 * relevant order line. It should not create 25 separate specifications.</p>
 *
 * <p>Customer-specific details that can differ between cakes in the same order
 * (such as an inscription, decoration, colour, or other customisation) should
 * be modelled separately from this reusable catalogue definition.</p>
 *
 * <p>The specification's database identity is {@link #id}. That identity
 * identifies the catalogue definition; it does not identify each cake made
 * from that definition.</p>
 */
@Entity
@Table(name = "cake_specifications")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class CakeSpecification {

    /**
     * Database-generated primary key identifying this catalogue specification.
     * It is shared by all orders that reference this same cake definition.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Human-readable catalogue name used to identify this cake offering,
     * for example, "8-Inch Round Vanilla".
     */
    @NotBlank
    @Column(nullable = false)
    private String name;

    /**
     * Geometric shape of the standard cake offering, represented by
     * {@link CakeShape}. This describes the catalogue product, not a unique
     * physical cake.
     */
    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CakeShape shape;

    /**
     * Standard size or dimensions of the cake, recorded as descriptive text
     * (for example, "8-inch"). The exact format to be kept consistent
     * throughout the catalogue.
     */
    @NotBlank
    @Column(nullable = false)
    private String dimension;

    /**
     * Number of tiers in the standard cake design. The constructor defaults
     * this value to 1 when a non-positive value is supplied.
     */
    @Column(name = "tier_count", nullable = false)
    private int tierCount;

    /**
     * Standard or default flavour of the cake base, for example, "Vanilla"
     * or "Chocolate". This is a property of the catalogue specification;
     * order-specific flavour changes may need separate modelling.
     */
    @NotBlank
    @Column(name = "base_flavor", nullable = false)
    private String baseFlavor;

    /**
     * Starting catalogue price for one cake made to this specification,
     * expressed in Uganda shillings (UGX). This is a per-cake base price,
     * not the total value of an order or batch.
     */
    @NotNull
    @DecimalMin(value = "0.01", message = "Base price must be greater than zero")
    @Column(name = "base_price_ugx", nullable = false, precision = 12, scale = 2)
    private BigDecimal basePriceUgx;

    /**
     * Set of icing types that the bakery can offer for cakes made to this
     * specification. This represents supported options, not the icing
     * selection for every individual customer order.
     */
    @ElementCollection(fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    @CollectionTable(name = "cake_specification_icings", joinColumns = @JoinColumn(name = "specification_id"))
    @Column(name = "icing_type", nullable = false)
    private Set<IcingType> supportedIcingTypes = new HashSet<>();

    /**
     * Indicates whether this specification is currently available for use
     * when creating new catalogue selections or orders. Deactivation does
     * not mean that previously created orders or historical records disappear.
     */
    @Column(nullable = false)
    private boolean active;

    /**
     * Creates a cake catalogue specification after validating its required
     * attributes and applying defaults.
     *
     * @param id database identifier; normally {@code null} for a new record
     * @param name human-readable catalogue name; must not be blank
     * @param shape standard cake shape; must not be {@code null}
     * @param dimension descriptive cake size or dimensions; must not be blank
     * @param tierCount number of tiers; defaults to 1 when not positive
     * @param baseFlavor standard cake-base flavour; must not be blank
     * @param basePriceUgx positive per-cake base price in UGX
     * @param supportedIcingTypes icing options supported for this specification;
     *                            defaults to an empty set when {@code null}
     * @param active whether the specification is available; defaults to {@code true}
     * @throws IllegalArgumentException if a required value is missing or the
     *                                  base price is not strictly positive
     */
    @Builder
    public CakeSpecification(Long id, String name, CakeShape shape, String dimension, int tierCount,
                             String baseFlavor, BigDecimal basePriceUgx, Set<IcingType> supportedIcingTypes,
                             Boolean active) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Cake specification name cannot be blank");
        }
        if (shape == null) {
            throw new IllegalArgumentException("Cake shape is required");
        }
        if (dimension == null || dimension.trim().isEmpty()) {
            throw new IllegalArgumentException("Cake dimension cannot be blank");
        }
        if (baseFlavor == null || baseFlavor.trim().isEmpty()) {
            throw new IllegalArgumentException("Base flavor cannot be blank");
        }
        if (basePriceUgx == null || basePriceUgx.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Base price must be strictly greater than zero");
        }

        this.id = id;
        this.name = name.trim();
        this.shape = shape;
        this.dimension = dimension.trim();
        this.tierCount = tierCount > 0 ? tierCount : 1;
        this.baseFlavor = baseFlavor.trim();
        this.basePriceUgx = basePriceUgx;
        this.supportedIcingTypes = supportedIcingTypes != null ? new HashSet<>(supportedIcingTypes) : new HashSet<>();
        this.active = active != null ? active : true;
    }

    /**
     * Marks this catalogue specification as unavailable for future selection.
     * The record remains stored for historical references.
     */
    public void deactivate() {
        this.active = false;
    }

    /**
     * Marks this catalogue specification as available for selection again.
     */
    public void activate() {
        this.active = true;
    }

    /**
     * Changes the standard per-cake base price for this specification.
     *
     * @param newPrice new positive base price in UGX
     * @throws IllegalArgumentException if the supplied price is {@code null},
     *                                  zero, or negative
     */
    public void updatePrice(BigDecimal newPrice) {
        if (newPrice == null || newPrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Base price must be strictly greater than zero");
        }
        this.basePriceUgx = newPrice;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || Hibernate.getClass(this) != Hibernate.getClass(other)) {
            return false;
        }
        CakeSpecification that = (CakeSpecification) other;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return Hibernate.getClass(this).hashCode();
    }
}
