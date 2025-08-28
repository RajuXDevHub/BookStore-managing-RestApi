package com.rai.bookstore.bookStoreProject.myService;


import com.rai.bookstore.bookStoreProject.myDto.BookInfoDto;
import com.rai.bookstore.bookStoreProject.myEntity.BooksEntity;
import com.rai.bookstore.bookStoreProject.myRepository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class StoreServiceImplement implements StoreService {

    private final BookRepository bookRepository ;
    private final ModelMapper modelMapper;


    @Override
    public List<BookInfoDto> getAllBooks() {
        List<BooksEntity> Books = bookRepository.findAll();

        return Books
                .stream()
                .map( books -> new BookInfoDto( books.getId() , books.getBookName() , books.getAuthorName() ,books.getBookDetails()))
                .toList();

    }

    @Override
    public BookInfoDto getBookById(Long id) {
        BooksEntity booksEntity = bookRepository.findById(id).orElseThrow( ()-> new IllegalArgumentException("Book not found with this id : "+id ));

        return modelMapper.map(booksEntity,BookInfoDto.class);



    }
}
