package com.rai.bookstore.bookStoreProject.myRepository;


import com.rai.bookstore.bookStoreProject.myEntity.BooksEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface BookRepository extends JpaRepository<BooksEntity,Long> {

}
