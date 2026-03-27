// Debounce Search App - Vanilla JavaScript
let debounceTimer = null;
let searchCount = 0;

// Debounce function
function debounce(func, delay) {
    return function(...args) {
        clearTimeout(debounceTimer);
        debounceTimer = setTimeout(() => func(...args), delay);
    };
}

// Perform search
async function performSearch(keyword) {
    if (!keyword.trim()) {
        document.getElementById('results').innerHTML = '';
        return;
    }

    document.getElementById('loading').style.display = 'inline';
    
    try {
        const response = await fetch(`/api/search?keyword=${encodeURIComponent(keyword)}`);
        const products = await response.json();
        
        searchCount++;
        document.getElementById('searchCount').textContent = searchCount;
        
        displayResults(products);
    } catch (error) {
        console.error('Search error:', error);
        document.getElementById('results').innerHTML = '<p class="no-results">Error loading results</p>';
    } finally {
        document.getElementById('loading').style.display = 'none';
    }
}

// Display results
function displayResults(products) {
    const resultsDiv = document.getElementById('results');
    
    if (products.length === 0) {
        resultsDiv.innerHTML = '<p class="no-results">No products found</p>';
        return;
    }

    let html = `<h2>Results (${products.length})</h2><div class="result-grid">`;
    
    products.forEach(product => {
        html += `
            <div class="result-card">
                <h3>${product.name}</h3>
                <p class="description">${product.description}</p>
                <p class="price">$${product.price}</p>
                <p class="category">Category: ${product.category}</p>
            </div>
        `;
    });
    
    html += '</div>';
    resultsDiv.innerHTML = html;
}

// Handle search input with debounce
const handleSearch = debounce((keyword) => {
    performSearch(keyword);
}, 300);

document.addEventListener('DOMContentLoaded', () => {
    const searchInput = document.getElementById('searchInput');
    
    searchInput.addEventListener('input', (e) => {
        document.getElementById('results').innerHTML = '';
        handleSearch(e.target.value);
    });
});

