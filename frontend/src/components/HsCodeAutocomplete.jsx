import React, { useState, useEffect, useRef } from 'react';
import { Search, X, Loader2, CheckCircle2 } from 'lucide-react';
import { get } from '../services/httpClient';

/**
 * L-7: HS Code Autocomplete Component
 * Provides search and autocomplete functionality for HS codes.
 * Fetches results from /api/hs-codes/search endpoint with 300ms debounce.
 */
export default function HsCodeAutocomplete({ 
  value, 
  onChange, 
  error, 
  onFocus, 
  onBlur,
  placeholder = "Search HS code or description (e.g., turmeric, 0910)" 
}) {
  const [inputValue, setInputValue] = useState(value || '');
  const [suggestions, setSuggestions] = useState([]);
  const [isOpen, setIsOpen] = useState(false);
  const [loading, setLoading] = useState(false);
  const [debounceTimer, setDebounceTimer] = useState(null);
  const [selectedIndex, setSelectedIndex] = useState(-1);
  
  const wrapperRef = useRef(null);
  const inputRef = useRef(null);

  // Sync input value with prop changes
  useEffect(() => {
    setInputValue(value || '');
  }, [value]);

  // Close dropdown when clicking outside
  useEffect(() => {
    function handleClickOutside(event) {
      if (wrapperRef.current && !wrapperRef.current.contains(event.target)) {
        setIsOpen(false);
      }
    }
    document.addEventListener('mousedown', handleClickOutside);
    return () => document.removeEventListener('mousedown', handleClickOutside);
  }, []);

  // Fetch HS code suggestions with debouncing
  const fetchSuggestions = async (query) => {
    if (!query || query.trim().length < 2) {
      setSuggestions([]);
      setLoading(false);
      return;
    }

    try {
      setLoading(true);
      const response = await get(`/hs-codes/search?query=${encodeURIComponent(query)}`);
      
      const results = response.data || [];
      setSuggestions(results);
      setIsOpen(results.length > 0);
    } catch (error) {
      console.error('Error fetching HS codes:', error);
      setSuggestions([]);
    } finally {
      setLoading(false);
    }
  };

  // Handle input change with debouncing
  const handleInputChange = (e) => {
    const newValue = e.target.value;
    setInputValue(newValue);
    setSelectedIndex(-1);

    // Clear existing timer
    if (debounceTimer) {
      clearTimeout(debounceTimer);
    }

    // Set new timer (300ms debounce)
    const timer = setTimeout(() => {
      fetchSuggestions(newValue);
    }, 300);

    setDebounceTimer(timer);

    // Also update parent immediately for uncontrolled typing
    onChange(newValue);
  };

  // Handle suggestion selection
  const handleSelectSuggestion = (suggestion) => {
    setInputValue(suggestion.code);
    onChange(suggestion.code);
    setIsOpen(false);
    setSuggestions([]);
    setSelectedIndex(-1);
  };

  // Handle keyboard navigation
  const handleKeyDown = (e) => {
    if (!isOpen || suggestions.length === 0) return;

    switch (e.key) {
      case 'ArrowDown':
        e.preventDefault();
        setSelectedIndex(prev => 
          prev < suggestions.length - 1 ? prev + 1 : prev
        );
        break;
      case 'ArrowUp':
        e.preventDefault();
        setSelectedIndex(prev => prev > 0 ? prev - 1 : -1);
        break;
      case 'Enter':
        e.preventDefault();
        if (selectedIndex >= 0 && selectedIndex < suggestions.length) {
          handleSelectSuggestion(suggestions[selectedIndex]);
        }
        break;
      case 'Escape':
        setIsOpen(false);
        setSelectedIndex(-1);
        break;
      default:
        break;
    }
  };

  // Clear input
  const handleClear = () => {
    setInputValue('');
    onChange('');
    setSuggestions([]);
    setIsOpen(false);
    inputRef.current?.focus();
  };

  return (
    <div ref={wrapperRef} className="relative w-full">
      {/* Input Field */}
      <div className="relative">
        <div className="absolute left-2.5 top-1/2 -translate-y-1/2 text-muted-foreground">
          <Search className="w-3.5 h-3.5" />
        </div>
        
        <input
          ref={inputRef}
          type="text"
          value={inputValue}
          onChange={handleInputChange}
          onKeyDown={handleKeyDown}
          onFocus={(e) => {
            if (onFocus) onFocus(e);
            if (inputValue.length >= 2) {
              fetchSuggestions(inputValue);
            }
          }}
          onBlur={onBlur}
          className={`input-claude font-mono w-full pl-8 pr-8 ${error ? 'border-destructive focus:border-destructive' : ''}`}
          placeholder={placeholder}
          autoComplete="off"
        />

        {/* Loading or Clear Button */}
        <div className="absolute right-2.5 top-1/2 -translate-y-1/2">
          {loading ? (
            <Loader2 className="w-3.5 h-3.5 text-muted-foreground animate-spin" />
          ) : inputValue ? (
            <button
              type="button"
              onClick={handleClear}
              className="text-muted-foreground hover:text-foreground transition-colors"
            >
              <X className="w-3.5 h-3.5" />
            </button>
          ) : null}
        </div>
      </div>

      {/* Suggestions Dropdown */}
      {isOpen && suggestions.length > 0 && (
        <div className="absolute z-50 w-full mt-1 bg-card border border-border rounded-lg shadow-lg max-h-64 overflow-y-auto">
          {suggestions.map((suggestion, index) => (
            <button
              key={suggestion.code}
              type="button"
              onClick={() => handleSelectSuggestion(suggestion)}
              className={`w-full text-left px-3 py-2 text-xs transition-colors cursor-pointer border-b border-border last:border-b-0 ${
                index === selectedIndex
                  ? 'bg-primary/10 text-primary'
                  : 'hover:bg-muted/50 text-foreground'
              }`}
            >
              <div className="flex items-start justify-between gap-2">
                <div className="flex-1 min-w-0">
                  <div className="font-mono font-semibold text-sm mb-0.5">
                    {suggestion.code}
                  </div>
                  <div className="text-muted-foreground line-clamp-2">
                    {suggestion.description}
                  </div>
                  {suggestion.section && (
                    <div className="text-[10px] text-muted-foreground mt-1">
                      Chapter {suggestion.chapter} • {suggestion.section}
                    </div>
                  )}
                </div>
                {index === selectedIndex && (
                  <CheckCircle2 className="w-4 h-4 text-primary flex-shrink-0 mt-0.5" />
                )}
              </div>
            </button>
          ))}
        </div>
      )}

      {/* No Results Message */}
      {isOpen && !loading && inputValue.length >= 2 && suggestions.length === 0 && (
        <div className="absolute z-50 w-full mt-1 bg-card border border-border rounded-lg shadow-lg p-3">
          <p className="text-xs text-muted-foreground text-center">
            No HS codes found for "{inputValue}". Try a different search term.
          </p>
        </div>
      )}

      {/* Error Message */}
      {error && (
        <p className="text-[11px] text-destructive font-medium mt-1 animate-fade-in">
          {error}
        </p>
      )}
    </div>
  );
}
