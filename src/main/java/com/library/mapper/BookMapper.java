package com.library.mapper;

import com.library.entity.Book;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface BookMapper {

    @Select("SELECT * FROM book")
    @Results({
        @Result(property = "publishTime", column = "publish_time")
    })
    List<Book> getAllBooks();

    @Select("SELECT * FROM book WHERE id=#{id}")
    @Results({
        @Result(property = "publishTime", column = "publish_time")
    })
    Book getBookById(@Param("id") int id);

    @Insert("INSERT INTO book(name, author, publisher, publish_time, description, image, stock) VALUES(#{name}, #{author}, #{publisher}, #{publishTime}, #{description}, #{image}, #{stock})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int addBook(Book book);

    @Update("UPDATE book SET stock = stock + #{change} WHERE id=#{bookId} AND stock + #{change} >= 0")
    int changeStock(@Param("bookId") int bookId, @Param("change") int change);

    @Update("UPDATE book SET name=#{name}, author=#{author}, publisher=#{publisher}, publish_time=#{publishTime}, description=#{description}, image=#{image} WHERE id=#{id}")
    int updateBook(Book book);

    @Delete("DELETE FROM book WHERE id=#{id}")
    int deleteBook(@Param("id") int id);

    @Select("SELECT stock FROM book WHERE id=#{id}")
    int getStockById(@Param("id") int id);

    @Update("UPDATE book SET stock = stock - 1 WHERE id=#{id} AND stock > 0")
    int decreaseStock(@Param("id") int id);

    @Update("UPDATE book SET stock = stock + 1 WHERE id=#{id}")
    int increaseStock(@Param("id") int id);
}
