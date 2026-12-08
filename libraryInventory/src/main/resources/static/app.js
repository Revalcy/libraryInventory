const API_URL = "http://localhost:8080/books";

async function fetchBooks() {
  console.log("Fetching books from Spring Boot...");

  try {
    const response = await fetch(API_URL);
    if (!response.ok) {
      throw new Error(`HTTP ${response.status}`);
    }

    const books = await response.json();
    console.log("Books received:", books);

    const bookList = document.getElementById("book-list");
    bookList.innerHTML = "";

    if (books.length === 0) {
      bookList.innerHTML = "<li><em>No books found in the database.</em></li>";
      return;
    }

    books.forEach((book) => {
      const li = document.createElement("li");

      const checkbox = document.createElement("input");
      checkbox.type = "checkbox";
      checkbox.checked = Boolean(book.isAvailable);
      checkbox.addEventListener("change", () => {
        toggleBook(book, checkbox.checked);
      });

      const title = document.createElement("strong");
      title.textContent = book.title;

      const status = document.createElement("span");
      status.textContent = ` [${book.isAvailable ? "Available" : "Not available"}] `;

      const deleteBtn = document.createElement("button");
      deleteBtn.type = "button";
      deleteBtn.textContent = "Delete";
      deleteBtn.addEventListener("click", () => {
        deleteBook(book.id);
      });

      li.append(checkbox, " ", title, status, deleteBtn);
      bookList.appendChild(li);
    });
  } catch (error) {
    console.error("Failed to load books:", error);
  }
}

document.getElementById("load-btn").addEventListener("click", fetchBooks);
