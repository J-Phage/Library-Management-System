// This is the URL of your Java Spring Boot backend
const API_URL = "http://localhost:8080/api/books";

// 1. Load books when the page finishes loading
document.addEventListener("DOMContentLoaded", () => {
    loadBooks();
});

// 2. Handle the "Save Book" form submission
document.getElementById("addBookForm").addEventListener("submit", async (e) => {
    e.preventDefault(); // Stop page from refreshing
    
    // Create a JSON object from the form inputs
    const newBook = {
        title: document.getElementById("title").value,
        author: document.getElementById("author").value,
        isbn: document.getElementById("isbn").value,
        category: document.getElementById("category").value,
        totalCopies: parseInt(document.getElementById("totalCopies").value)
    };

    try {
        // Send POST request to Java Backend
        const response = await fetch(API_URL, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(newBook)
        });

        if (response.ok) {
            alert("✅ Book saved successfully!");
            document.getElementById("addBookForm").reset();
            loadBooks(); // Refresh the table
        } else {
            alert("❌ Error saving book. Check if ISBN is unique.");
        }
    } catch (error) {
        console.error("Error:", error);
        alert("❌ Could not connect to backend. Is it running?");
    }
});

// 3. Function to fetch books from backend and display them
async function loadBooks(searchQuery = "") {
    const url = searchQuery ? `${API_URL}?search=${searchQuery}` : API_URL;
    
    try {
        const response = await fetch(url);
        const books = await response.json();
        
        const tbody = document.querySelector("#booksTable tbody");
        tbody.innerHTML = ""; // Clear existing rows

        if (books.length === 0) {
            tbody.innerHTML = "<tr><td colspan='6'>No books found.</td></tr>";
            return;
        }

        books.forEach(book => {
            // Style the availability like your mockup
            const availableText = book.availableCopies > 0 
                ? `<span style="color: green; font-weight: bold;">${book.availableCopies}</span>` 
                : `<span style="color: red; font-weight: bold;">0</span>`;

            const row = `
                <tr>
                    <td>${book.bookId}</td>
                    <td>${book.title}</td>
                    <td>${book.author}</td>
                    <td>${book.category || 'N/A'}</td>
                    <td>${book.totalCopies}</td>
                    <td>${availableText}</td>
                </tr>
            `;
            tbody.innerHTML += row;
        });
    } catch (error) {
        console.error("Error fetching books:", error);
    }
}

// 4. Search functionality (runs when you type in the search box)
let searchTimeout;
function searchBooks() {
    clearTimeout(searchTimeout);
    // Wait 300ms after user stops typing before searching
    searchTimeout = setTimeout(() => {
        const query = document.getElementById("searchInput").value;
        loadBooks(query);
    }, 300);
}