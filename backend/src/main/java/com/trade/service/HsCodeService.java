package com.trade.service;

import com.trade.dto.hscode.HsCodeSearchResult;

import java.util.List;

/**
 * L-7: Service interface for HS Code operations.
 */
public interface HsCodeService {
    
    /**
     * Search HS codes by partial code or description.
     * Returns up to 20 results for autocomplete functionality.
     * 
     * @param query Search term (can be partial code or description keywords)
     * @return List of matching HS codes with descriptions
     */
    List<HsCodeSearchResult> searchHsCodes(String query);
    
    /**
     * Get HS code details by exact code.
     * 
     * @param code The HS code to look up
     * @return HS code details if found, empty optional otherwise
     */
    HsCodeSearchResult getHsCodeByCode(String code);
}
