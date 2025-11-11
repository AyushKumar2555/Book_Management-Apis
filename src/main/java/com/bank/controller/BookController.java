package com.bank.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bank.entity.Book;
import com.bank.service.BookService;
import com.bank.service.BookServiceimpl;import jakarta.websocket.server.PathParam;

@RestController
@RequestMapping("/api")
public class BookController 
{

    
   private BookService bookService;

	public BookController(BookService bookService) {
		
		
		
		this.bookService = bookService;
	}
	
	@PostMapping("/books")
	public Book addBook(@RequestBody Book book)
	{
		return bookService.saveBook(book);
	}
	@GetMapping("/books")
	public List<Book> getBooks()
	{
		List<Book> books=bookService.getList();
		return books;
	}
	@GetMapping("/books/{id}")
	public Book getBook(@PathVariable int id) {
	    return bookService.getBook(id);
	}

	@PutMapping("/books/{id}")
	public Book updateBook(@PathVariable int id,@RequestBody Book newBook)
	{
		Book updateBook = bookService.updateOrSaveProduct(id,newBook);
		return updateBook;
	}
	@DeleteMapping("/books/{id}")
	public String deleteBook(@PathVariable int id) {
	    bookService.deleteById(id);
	    return "Book deleted successfully";
	}

	@PatchMapping("/books/{id}")
	public Book updateBookPartially(@PathVariable int id, @RequestBody Book partialBook) {
	    return bookService.updateBookPartially(id, partialBook);
	}

	
	
    
}
