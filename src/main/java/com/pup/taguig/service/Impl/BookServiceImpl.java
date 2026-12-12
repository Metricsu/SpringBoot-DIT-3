package com.pup.taguig.service.Impl;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pup.taguig.dto.BookResponseDTO;
import com.pup.taguig.model.Book;
import com.pup.taguig.repository.BookMapper;
import com.pup.taguig.service.BookService;

@Service
public class BookServiceImpl implements BookService {

	@Autowired
	private BookMapper bookMapper;

	private boolean isBlank (String text) {
		return text == null || text.trim().isEmpty();
	}

	@Override
	public Map<String, String> validate (Book book) {
		Map<String, String> errors = new LinkedHashMap<>();

		if (isBlank(book.getIsbn())) {
			errors.put("isbn", "isbn must not be blank");
		}
		if (isBlank(book.getTitle())) {
			errors.put("title", "title must not be blank");
		}
		if (isBlank(book.getAuthor())) {
			errors.put("author", "author must not be blank");
		}

		if (book.getPrice() == null) {
			errors.put("price", "price is required");
		} else if (book.getPrice().signum() < 0) {
			errors.put("price", "price must not be negative");
		}

		if (book.getQuantity() == null) {
			errors.put("quantity", "quantity is required");
		} else if (book.getQuantity() < 0) {
			errors.put("quantity", "quantity must not be negative");
		}

		return errors;
	}

	@Override
	public Long create (Book book) {
		book.setId(null);
		bookMapper.insert(book);
		return book.getId();
	}

	@Override
	public Book findById (Long id) {
		return bookMapper.findById(id);
	}

	@Override
	public Book update (Long id, Book book) {
		book.setId(id);
		bookMapper.update(book);
		return bookMapper.findById(id);
	}

	@Override
	public boolean delete (Long id) {
		int rows = bookMapper.deleteById(id);
		return rows > 0;
	}

	@Override
	public List<BookResponseDTO> retrieveAllBooks() {
		return bookMapper.findAll().stream()
				// Book -> BookResponseDTO
				.map(book -> new BookResponseDTO(book))
				.toList();
	}
}