package com.restaurant.minitest.controller;

import com.restaurant.minitest.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    private List<Book> books;

    public BookController() {
        initializeBooks();
    }

    private void initializeBooks() {
        books = new ArrayList<>();
        books.add(new Book(1, "Truyen Kieu", "Bui Thai Son", 250000));
        books.add(new Book(2, "Chi Pheo", "Vu Dinh Kien", 350000));
        books.add(new Book(3, "Giac mo tuoi tre", "Nguyen Quang Huy", 180000));
        books.add(new Book(4, "Dat nuoc", "Nguyen Tien Loc", 420000));
        books.add(new Book(5, "Lich su Viet Nam", "Do Tri Cong", 290000));
    }

    @RequestMapping("")
    public String listBooks(Model model) {
        model.addAttribute("books", books);
        return "books/list";
    }

    @RequestMapping("/{id}")
    public String bookDetail(@PathVariable int id, Model model) {
        Book book = findBookById(id);
        if (book != null) {
            model.addAttribute("book", book);
            return "books/detail";
        }
        return "redirect:/books";
    }

    private Book findBookById(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }
}
