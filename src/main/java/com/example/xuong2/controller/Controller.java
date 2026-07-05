package com.example.xuong2.controller;

import com.example.xuong2.model.Author;
import com.example.xuong2.model.Book;
import com.example.xuong2.model.Publisher;
import com.example.xuong2.model.User;
import com.example.xuong2.repo.AuthorRepo;
import com.example.xuong2.repo.BookRepo;
import com.example.xuong2.repo.PublisherRepo;
import com.example.xuong2.repo.UserRepo;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@org.springframework.stereotype.Controller

public class Controller {

    @Autowired
    private BookRepo bookRepo;

    @Autowired
    private AuthorRepo authorRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PublisherRepo publisherRepo;

    @GetMapping("/login")
    public String LoginInfo(HttpSession session) {
        if (session.getAttribute("user") != null) {
            return "redirect:home";
        }
        return "login";
    }

    @PostMapping("/login")
    public String Login(@RequestParam("username") String username, @RequestParam("password") String password, HttpSession session, Model model) {
        User user = userRepo.findById(username).orElse(null);
        if (user != null && user.getPassword().equals(password)) {
            session.setAttribute("user", user);
            return "redirect:home";
        }

        model.addAttribute("user", user);
        return "login";
    }

    @GetMapping("/home")
    public String HomePage(@RequestParam(required = false) String keyword,
                           HttpSession session,
                           Model model) {
        User user = (User) session.getAttribute("user");
        model.addAttribute("user", user);

        System.out.println("Keyword = " + keyword);
        List<Book> books;

        if (keyword == null || keyword.isBlank()) {
            books = bookRepo.findAll();
        } else {
            books = bookRepo.SearchByKeyword(keyword);
        }

        model.addAttribute("book", books);

        return "home";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("authors", authorRepo.findAll());
        model.addAttribute("publishers", publisherRepo.findAll());
        return "add";
    }

    @PostMapping("/add")
    public String AddBook(Model model, @Valid @ModelAttribute Book book, Errors errors,
                          @RequestParam("pubId") String pubId,
                          @RequestParam("authId") String authId) {

        Publisher pub = publisherRepo.findById(pubId).orElse(null);
        book.setPub(pub);

        Author au = authorRepo.findById(authId).orElse(null);
        book.setAu(au);

        if (bookRepo.existsById(book.getBookId())) {
            errors.rejectValue("bookId", null, "Book ID đã tồn tại");
        }

        if (errors.hasErrors()) {
            model.addAttribute("authors", authorRepo.findAll());
            model.addAttribute("publishers", publisherRepo.findAll());
            return "add";
        }

        bookRepo.save(book);
        return "redirect:/home";
    }

    @GetMapping("/detail")
    public String Detail(@RequestParam("id") String id, Model model) {
        Book book = bookRepo.findById(id).orElse(null);
        model.addAttribute("book", book);
        model.addAttribute("authors", authorRepo.findAll());
        model.addAttribute("publishers", publisherRepo.findAll());

        return "detail";
    }

    @PostMapping("/update")
    public String Update(Model model, @Valid @ModelAttribute Book book, Errors errors,
                         @RequestParam("pubId") String pubId,
                         @RequestParam("authId") String authId) {

        Publisher pub = publisherRepo.findById(pubId).orElse(null);
        book.setPub(pub);

        Author au = authorRepo.findById(authId).orElse(null);
        book.setAu(au);

        if (errors.hasErrors()) {
            model.addAttribute("authors", authorRepo.findAll());
            model.addAttribute("publishers", publisherRepo.findAll());
            return "detail";
        }

        bookRepo.save(book);
        return "redirect:/home";
    }

    @PostMapping("/remove")
    public String Remove(@RequestParam("id") String id) {
        bookRepo.deleteById(id);
        return "redirect:/home";
    }
}
