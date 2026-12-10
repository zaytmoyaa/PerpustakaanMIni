package com.moyaa.perpustakaanmini.data

import com.moyaa.perpustakaanmini.model.Book

class BookRepository {
    fun getAllBooks(): List<Book> = sampleBooks
}