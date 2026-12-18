package com.trade.dto.hscode;

import lombok.*;

/**
 * L-7: DTO for HS Code search results used in autocomplete.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HsCodeSearchResult {
    
    /**
     * The HS code (e.g., "0910.30")
     */
    private String code;
    
    /**
     * Description of the product category
     */
    private String description;
    
    /**
     * Chapter number for grouping
     */
    private String chapter;
    
    /**
     * Section name
     */
    private String section;
    
    /**
     * Display text for autocomplete (formatted as "code - description")
     */
    private String displayText;
    
    /**
     * Create a search result from an HsCode entity.
     */
    public static HsCodeSearchResult fromEntity(com.trade.regulatory.entity.HsCode hsCode) {
        return HsCodeSearchResult.builder()
                .code(hsCode.getCode())
                .description(hsCode.getDescription())
                .chapter(hsCode.getChapter())
                .section(hsCode.getSection())
                .displayText(hsCode.getCode() + " - " + hsCode.getDescription())
                .build();
    }
}
