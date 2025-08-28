package com.rai.bookstore.bookStoreProject.MyController;


import com.rai.bookstore.bookStoreProject.myDto.BookInfoDto;
import com.rai.bookstore.bookStoreProject.myService.StoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor


@RequestMapping("/bookStore")
public class Controller {

    private final StoreService storeService;

    @GetMapping
    public String showHealth(){
        return "Yes This runs fine !!!";
    }


    @GetMapping("/books")
    public List<BookInfoDto> showAllBooks(){
        return storeService.getAllBooks();
    }

    @GetMapping("/books/{id}")
    public BookInfoDto showBookById(@PathVariable Long id ){
        return storeService.getBookById(id);

    }

}
