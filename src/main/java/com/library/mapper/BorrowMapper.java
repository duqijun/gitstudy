package com.library.mapper;

import com.library.entity.Borrow;
import org.apache.ibatis.annotations.*;
import java.util.List;
import java.sql.Timestamp;

@Mapper
public interface BorrowMapper {

    @Insert("INSERT INTO borrow(user_id, book_id, borrow_time, status) VALUES(#{userId}, #{bookId}, #{borrowTime}, 0)")
    int insertBorrow(@Param("userId") int userId, @Param("bookId") int bookId, @Param("borrowTime") Timestamp borrowTime);

    @Select("SELECT * FROM borrow WHERE user_id=#{userId} AND book_id=#{bookId} AND status=0")
    Borrow checkAlreadyBorrowed(@Param("userId") int userId, @Param("bookId") int bookId);

    @Select("SELECT b.*, book.name as book_name, book.image as book_image " +
            "FROM borrow b LEFT JOIN book ON b.book_id = book.id " +
            "WHERE b.user_id=#{userId} AND b.status=0 ORDER BY b.borrow_time DESC")
    @Results({
        @Result(property = "userId", column = "user_id"),
        @Result(property = "bookId", column = "book_id"),
        @Result(property = "borrowTime", column = "borrow_time"),
        @Result(property = "returnTime", column = "return_time"),
        @Result(property = "bookName", column = "book_name"),
        @Result(property = "bookImage", column = "book_image")
    })
    List<Borrow> getUserBorrows(@Param("userId") int userId);

    @Select("SELECT COUNT(*) FROM borrow WHERE user_id=#{userId} AND status=0")
    int getUserBorrowCount(@Param("userId") int userId);

    @Update("UPDATE borrow SET status=1, return_time=#{returnTime} WHERE user_id=#{userId} AND book_id=#{bookId} AND status=0")
    int returnBook(@Param("userId") int userId, @Param("bookId") int bookId, @Param("returnTime") Timestamp returnTime);
}
