import React, { useState, useEffect, useCallback, useRef } from 'react';
import axios from 'axios';
import './App.css';

function App() {
    const [query, setQuery] = useState('');
    const [results, setResults] = useState([]);
    const [loading, setLoading] = useState(false);
    const [searchCount, setSearchCount] = useState(0);
    const debounceTimer = useRef(null);

    // Debounce search function
    const performSearch = useCallback(async (searchQuery) => {
        if (!searchQuery.trim()) {
            setResults([]);
            return;
        }

        setLoading(true);
        try {
            const response = await axios.get(`/api/search`, {
                params: { keyword: searchQuery }
            });
            setResults(response.data);
            setSearchCount(prev => prev + 1);
        } catch (error) {
            console.error('Search error:', error);
            setResults([]);
        } finally {
            setLoading(false);
        }
    }, []);

    // Handle input change with debounce
    const handleSearchChange = (e) => {
        const value = e.target.value;
        setQuery(value);

        // Clear existing timer
        if (debounceTimer.current) {
            clearTimeout(debounceTimer.current);
        }

        // Set new timer (300ms debounce)
        debounceTimer.current = setTimeout(() => {
            performSearch(value);
        }, 300);
    };

    return (
        <div className="container">
            <div className="header">
                <h1>Full-Stack Search Application</h1>
                <p>Spring Boot + React + SQL Server in Docker</p>
            </div>

            <div className="search-box">
                <input
                    type="text"
                    placeholder="Search products... (debounce 300ms)"
                    value={query}
                    onChange={handleSearchChange}
                    className="search-input"
                />
                {loading && <span className="loading">Searching...</span>}
            </div>

            <div className="stats">
                <p>Total searches: {searchCount}</p>
            </div>

            <div className="results">
                {results.length > 0 ? (
                    <>
                        <h2>Results ({results.length})</h2>
                        <div className="result-grid">
                            {results.map((item) => (
                                <div key={item.id} className="result-card">
                                    <h3>{item.name}</h3>
                                    <p className="description">{item.description}</p>
                                    <p className="price">${item.price}</p>
                                    <p className="category">Category: {item.category}</p>
                                </div>
                            ))}
                        </div>
                    </>
                ) : query && !loading ? (
                    <p className="no-results">No products found</p>
                ) : (
                    <p className="placeholder">Enter a search term to begin</p>
                )}
            </div>
        </div>
    );
}

export default App;
