package com.library.service;

import com.library.entity.Borrow;
import com.library.mapper.BookMapper;
import com.library.mapper.BorrowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.util.List;

@Service
public class BorrowService {

    @Autowired
    private BorrowMapper borrowMapper;

    @Autowired
    private BookMapper bookMapper;

    private static final int MAX_BORROW_COUNT = 5;

    @Transactional
    public boolean borrowBook(int userId, int bookId) {
        // 检查是否已借阅
        if (borrowMapper.checkAlreadyBorrowed(userId, bookId) != null) {
            return false;
        }
        // 检查借阅数量
        if (borrowMapper.getUserBorrowCount(userId) >= MAX_BORROW_COUNT) {
            return false;
        }
        // 检查库存
        int stock = bookMapper.getStockById(bookId);
        if (stock <= 0) {
            return false;
        }
        // 减少库存
        if (bookMapper.decreaseStock(bookId) == 0) {
            return false;
        }
        // 插入借阅记录
        Timestamp now = new Timestamp(System.currentTimeMillis());
        return borrowMapper.insertBorrow(userId, bookId, now) > 0;
    }

    public List<Borrow> getUserBorrows(int userId) {
        return borrowMapper.getUserBorrows(userId);
    }

    public int getUserBorrowCount(int userId) {
        return borrowMapper.getUserBorrowCount(userId);
    }

    @Transactional
    public boolean returnBook(int userId, int bookId) {
        Timestamp now = new Timestamp(System.currentTimeMillis());
        int result = borrowMapper.returnBook(userId, bookId, now);
        if (result > 0) {
            // 增加库存
            bookMapper.increaseStock(bookId);
            return true;
        }
        return false;
    }

    public boolean canBorrow(int userId) {
        return borrowMapper.getUserBorrowCount(userId) < MAX_BORROW_COUNT;
    }

    public boolean isAlreadyBorrowed(int userId, int bookId) {
        return borrowMapper.checkAlreadyBorrowed(userId, bookId) != null;
    }
}
