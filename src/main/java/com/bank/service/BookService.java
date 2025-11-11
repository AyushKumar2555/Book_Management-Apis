package com.bank.service;

import java.util.List;

import com.bank.entity.Book;

public interface BookService {

	Book saveBook(Book book);

	List<Book> getList();

	Book getBook(int id);

	Book updateOrSaveProduct(int id, Book newBook);

	void deleteById(int id);

	Book updateBookPartially(int id, Book partialBook);

	

	

}
