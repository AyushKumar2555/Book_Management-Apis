package com.bank.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bank.entity.Book;
import com.bank.repository.BookRepository;

@Service
public class BookServiceimpl implements BookService
{
   private BookRepository bookRepository;

   public BookServiceimpl(BookRepository bookRepository) {
	
	this.bookRepository = bookRepository;
   }

   public Book saveBook(Book book) {
	
	return bookRepository.save(book);
   }

   @Override
   public List<Book> getList() {
	// TODO Auto-generated method stub
	return bookRepository.findAll();
   }

   @Override
   public Book getBook(int id) {
	
	return bookRepository.findById(id).orElse(null);
   }

   @Override
   public Book updateOrSaveProduct(int id, Book newBook) {
	if(bookRepository.existsById(id))
	{
		newBook.setId(id);
		
	}
	
	return bookRepository.save(newBook);
   }

   @Override
   public void deleteById(int id) {
       Book existingBook = bookRepository.findById(id)
               .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));

       bookRepository.delete(existingBook);
   }

   
   @Override
   public Book updateBookPartially(int id, Book partialBook) {
       Book existing = bookRepository.findById(id)
               .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));

       // Only update fields that the user sends
       if (partialBook.getTitle() != null) {
           existing.setTitle(partialBook.getTitle());
       }
       if (partialBook.getAuthor() != null) {
           existing.setAuthor(partialBook.getAuthor());
       }
       if (partialBook.getIsbn() != null) {
           existing.setIsbn(partialBook.getIsbn());
       }
       if (partialBook.getPublishedDate() != null) {
           existing.setPublishedDate(partialBook.getPublishedDate());
       }
       if (partialBook.getPrice() != null) {
           existing.setPrice(partialBook.getPrice());
       }

       return bookRepository.save(existing);
   }


  
   
   
}
