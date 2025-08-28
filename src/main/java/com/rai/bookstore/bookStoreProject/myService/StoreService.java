package com.rai.bookstore.bookStoreProject.myService;



import com.rai.bookstore.bookStoreProject.myDto.BookInfoDto;

import java.util.List;

public interface StoreService {

    List<BookInfoDto> getAllBooks(); //* This is for Showing all books

    BookInfoDto getBookById(Long id);
}
