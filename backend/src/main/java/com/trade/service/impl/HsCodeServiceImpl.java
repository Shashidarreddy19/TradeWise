package com.trade.service.impl;

import com.trade.dto.hscode.HsCodeSearchResult;
import com.trade.exception.ResourceNotFoundException;
import com.trade.regulatory.entity.HsCode;
import com.trade.regulatory.repository.HsCodeRepository;
import com.trade.service.HsCodeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * L-7: Implementation of HS Code service.
 * Provides HS code lookup and autocomplete functionality.
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true, transactionManager = "tradeDataTransactionManager")
public class HsCodeServiceImpl implements HsCodeService {

    private final HsCodeRepository hsCodeRepository;

    private static final int MAX_RESULTS = 20;

    @Override
    public List<HsCodeSearchResult> searchHsCodes(String query) {
        if (query == null || query.trim().isEmpty()) {
            log.warn("Empty query provided for HS code search");
            return List.of();
        }

        String trimmedQuery = query.trim();
        
        // Minimum 2 characters to prevent overly broad searches
        if (trimmedQuery.length() < 2) {
            log.debug("Query too short for HS code search: {}", trimmedQuery);
            return List.of();
        }

        log.debug("Searching HS codes with query: {}", trimmedQuery);
        
        List<HsCode> results = hsCodeRepository.searchHsCodes(trimmedQuery);
        
        // Limit results to prevent overwhelming the frontend
        List<HsCode> limitedResults = results.stream()
                .limit(MAX_RESULTS)
                .collect(Collectors.toList());
        
        log.debug("Found {} HS code matches (showing {})", results.size(), limitedResults.size());
        
        return limitedResults.stream()
                .map(HsCodeSearchResult::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public HsCodeSearchResult getHsCodeByCode(String code) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("HS code cannot be empty");
        }

        String trimmedCode = code.trim();
        
        HsCode hsCode = hsCodeRepository.findByCode(trimmedCode)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "HS Code not found: " + trimmedCode));
        
        return HsCodeSearchResult.fromEntity(hsCode);
    }
}
