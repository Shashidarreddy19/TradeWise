package com.trade.regulatory.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * L-7: Harmonized System (HS) Code entity from TradeData database.
 * Represents product classification codes used for customs and trade.
 * READ-ONLY entity - managed by the data pipeline.
 */
@Entity
@Table(name = "hs_codes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HsCode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The HS code (e.g., "0910.30", "8471.30.00")
     * Usually 6-10 digits, may include dots for formatting.
     */
    @Column(name = "code", nullable = false, unique = true, length = 20)
    private String code;

    /**
     * Description of the product category represented by this HS code.
     * Example: "Turmeric (curcuma)" for code 0910.30
     */
    @Column(name = "description", nullable = false, columnDefinition = "TEXT")
    private String description;

    /**
     * Chapter number (first 2 digits of HS code).
     * Example: "09" for spices, "84" for machinery
     */
    @Column(name = "chapter", length = 2)
    private String chapter;

    /**
     * Section name from the HS nomenclature.
     * Example: "Vegetable Products" for chapter 09
     */
    @Column(name = "section", length = 255)
    private String section;

    /**
     * Whether this code is currently active/valid.
     * Codes can be deprecated over time as classifications change.
     */
    @Column(name = "is_active")
    @Builder.Default
    private Boolean isActive = true;
}
