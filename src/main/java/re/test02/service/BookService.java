package re.test02.service;

import org.springframework.stereotype.Service;
import re.test02.model.Book;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {
    private static List<Book> books = new ArrayList<>();
    private static Long currentId = 1L;

    public BookService() {
        if(books.isEmpty()) {
            save(new Book(null, "Example 1", "Example 1", "Khoa học", 2008, 464, "Example 1"));
            save(new Book(null, "Example 2", "Example 2", "Thiếu nhi", 1941, 150, "Example 2"));
            save(new Book(null, "Example 3", "Example 3", "Lịch sử", 1993, 1200, "Example 3"));
            save(new Book(null, "Example 4", "Example 4", "Tiểu thuyết", 1979, 600, "Example 4"));
        }
    }

    public void save(Book book) {
        if (book.getId() == null) {
            book.setId(currentId++);
            books.add(book);
        } else {
            for (int i = 0; i < books.size(); i++) {
                if (books.get(i).getId().equals(book.getId())) {
                    books.set(i, book);
                    break;
                }
            }
        }
    }

    public Book findById(Long id) {
        return books.stream().filter(b -> b.getId().equals(id)).findFirst().orElse(null);
    }

    public void delete(Long id) {
        books.removeIf(b -> b.getId().equals(id));
    }

    public List<Book> getBooks(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return books;
        }

        String kw = keyword.toLowerCase().trim();
        return books.stream().filter(b ->
                b.getTitle().toLowerCase().contains(kw) ||
                        b.getAuthor().toLowerCase().contains(kw)
        ).collect(Collectors.toList());
    }
}