package com.trade.controller;

import com.trade.dto.hscode.HsCodeSearchResult;
import com.trade.dto.ApiResponse;
import com.trade.service.HsCodeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * L-7: REST controller for HS Code lookup and autocomplete.
 * Provides endpoints for searching HS codes to assist exporters
 * in finding correct product classifications.
 */
@RestController
@RequestMapping("/api/hs-codes")
@RequiredArgsConstructor
@Slf4j
public class HsCodeController {

    private final HsCodeService hsCodeService;

    /**
     * L-7: Search HS codes by partial code or description.
     * Used for autocomplete functionality in the frontend.
     * 
     * GET /api/hs-codes/search?query=turmeric
     * GET /api/hs-codes/search?query=0910
     * 
     * @param query Search term (minimum 2 characters)
     * @return List of matching HS codes with descriptions (max 20 results)
     */
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<HsCodeSearchResult>>> searchHsCodes(
            @RequestParam(required = false) String query) {
        
        log.debug("HS code search request with query: {}", query);
        
        if (query == null || query.trim().length() < 2) {
            return ResponseEntity.ok(ApiResponse.success(
                    "Query too short. Minimum 2 characters required.",
                    List.of()
            ));
        }

        List<HsCodeSearchResult> results = hsCodeService.searchHsCodes(query);
        
        String message = results.isEmpty() 
                ? "No HS codes found matching query: " + query
                : String.format("Found %d HS code(s) matching query: %s", results.size(), query);
        
        return ResponseEntity.ok(ApiResponse.success(message, results));
    }

    /**
     * Get HS code details by exact code.
     * 
     * GET /api/hs-codes/0910.30
     * 
     * @param code The HS code to look up
     * @return HS code details
     */
    @GetMapping("/{code}")
    public ResponseEntity<ApiResponse<HsCodeSearchResult>> getHsCode(@PathVariable String code) {
        log.debug("HS code lookup request for code: {}", code);
        
        HsCodeSearchResult result = hsCodeService.getHsCodeByCode(code);
        
        return ResponseEntity.ok(ApiResponse.success(
                "HS code retrieved successfully",
                result
        ));
    }
}
