package com.pup.taguig.service;

import java.util.List;
import java.util.Map;

import com.pup.taguig.dto.BookResponseDTO;
import com.pup.taguig.model.Book;

public interface BookService {

	Map<String, String> validate (Book book);

	Long create (Book book);

	List<BookResponseDTO> retrieveAllBooks ();

	Book findById (Long id);

	Book update (Long id, Book book);

	boolean delete (Long id);
}