package com.trade.regulatory.repository;

import com.trade.regulatory.entity.HsCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * L-7: Repository for HS Code lookup and autocomplete functionality.
 * Queries the TradeData database (READ-ONLY).
 */
@Repository
public interface HsCodeRepository extends JpaRepository<HsCode, Long> {

    /**
     * Find HS code by exact code match.
     */
    Optional<HsCode> findByCode(String code);

    /**
     * L-7: Search HS codes by partial code or description match.
     * Supports autocomplete functionality for the frontend.
     * 
     * @param query Search term (can match code or description)
     * @return List of matching HS codes, limited to top 20 results
     */
    @Query("SELECT h FROM HsCode h WHERE " +
           "h.isActive = true AND (" +
           "LOWER(h.code) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(h.description) LIKE LOWER(CONCAT('%', :query, '%'))" +
           ") ORDER BY " +
           "CASE WHEN LOWER(h.code) LIKE LOWER(CONCAT(:query, '%')) THEN 1 " +
           "     WHEN LOWER(h.code) LIKE LOWER(CONCAT('%', :query, '%')) THEN 2 " +
           "     ELSE 3 END, " +
           "h.code ASC")
    List<HsCode> searchHsCodes(@Param("query") String query);

    /**
     * Find all active HS codes by chapter.
     */
    List<HsCode> findByChapterAndIsActiveTrueOrderByCodeAsc(String chapter);
}
