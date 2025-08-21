package com.bookstore.controller; //basically used for redirection of pages and also adding of database

import com.bookstore.entity.Book;
import com.bookstore.entity.MyBookList;
import com.bookstore.service.BookService;
import com.bookstore.service.MybookListService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class BookController {
    private final MybookListService mybookListService;
    private final BookService bookService;

    @GetMapping("/")
    public String home() {
        return "home";
    }

    @GetMapping("/book_register")
    public String bookRegister(Model model) {
        model.addAttribute("book", new Book());
        return "bookRegister";
    }

    @GetMapping("/available_books")
    public ModelAndView getAllBook() {
        List<Book> list = bookService.getAllBook();
//        ModelAndView m = new ModelAndView();
//        m.setViewName("bookList");
//        m.addObject("book",list);
        ModelAndView modelAndView = new ModelAndView("booklist", "book", list);
        return modelAndView;
    }

    @PostMapping("/save")
    public String addBook(@ModelAttribute Book b) {
        bookService.save(b);
        return "redirect:/available_books";
    }


    @GetMapping("/my_books")
    public String getMyBooks(Model model) {
        List<MyBookList> list = mybookListService.getAllMyBooks();
        model.addAttribute("book", list);
        // Add attributes to model if needed
        return "myBooks"; // this must be in src/main/resources/templates/myBooks.html
    }

    @RequestMapping("/mybooks/add/{id}")
    public String getMyList(@PathVariable("id") int id) {
        Book b = bookService.getBookById(id);
        MyBookList mb = new MyBookList(b.getId(), b.getName(), b.getAuthor(), b.getPrice());
        mybookListService.saveMybooks(mb);
        return "redirect:/my_books";
    }

    @RequestMapping("/editBook/{id}")
    public String editBook(@PathVariable("id") int id, Model model) {
        Book b = bookService.getBookById(id);
        model.addAttribute("book", b);
        return " bookEdit";
    }

}

