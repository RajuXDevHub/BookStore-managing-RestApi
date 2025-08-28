package com.rai.bookstore.bookStoreProject.myDto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class BookInfoDto {
    
    private long id ;
    private String bookName ;
    private String authorName ;
    private String bookDetails ;



}
