package com.ncrfoodreview.controller;

import com.ncrfoodreview.dao.BookmarkDAO;

public class BookmarkController {
    private BookmarkDAO bookmarkDAO;

    public BookmarkController() {
        this.bookmarkDAO = new BookmarkDAO();
    }

    public boolean addBookmark(String userId, String restaurantId) {
        return bookmarkDAO.addBookmark(userId, restaurantId);
    }
}
