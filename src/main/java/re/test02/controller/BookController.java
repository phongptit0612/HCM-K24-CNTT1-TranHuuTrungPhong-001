package re.test02.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import re.test02.model.Book;
import re.test02.service.BookService;

import java.time.Year;
import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @ModelAttribute("genres")
    public List<String> getGenres() {
        return Arrays.asList("Khoa học", "Tiểu thuyết", "Lịch sử", "Thiếu nhi");
    }

    @GetMapping
    public String list(@RequestParam(required = false) String keyword, Model model) {
        List<Book> data = bookService.getBooks(keyword);
        model.addAttribute("data", data);
        model.addAttribute("keyword", keyword);
        model.addAttribute("totalItems", data.size());
        return "books";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("book", new Book());
        return "book-form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Book book = bookService.findById(id);
        if (book == null) return "redirect:/books";
        model.addAttribute("book", book);
        return "book-form";
    }

    @PostMapping("/save")
    public String saveBook(@Valid @ModelAttribute("book") Book book, BindingResult result, Model model) {
        if (book.getYear() != null && book.getYear() > Year.now().getValue()) {
            result.rejectValue("year", "error.book", "Năm xuất bản không được lớn hơn năm hiện tại (" + Year.now().getValue() + ")");
        }

        if (result.hasErrors()) {
            return "book-form";
        }

        bookService.save(book);
        return "redirect:/books";
    }

    @PostMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.delete(id);
        return "redirect:/books";
    }
}