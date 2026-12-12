package com.pup.taguig.controller;

import java.net.URI;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.pup.taguig.dto.BookResponseDTO;
import com.pup.taguig.model.Book;
import com.pup.taguig.service.BookService;

@RestController
@RequestMapping("/api/books")
public class BookController {

	@Autowired
	private BookService bookService;

	@PostMapping
	public ResponseEntity<?> create (@RequestBody Book book) {
		Map<String, String> errors = bookService.validate(book);
		if (!errors.isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
		}

		try {
			Long id = bookService.create(book);

			URI location = ServletUriComponentsBuilder.fromCurrentRequest()
					.path("/{id}").buildAndExpand(id).toUri();

			return ResponseEntity.created(location).body(Map.of("id", id));
		} catch (DuplicateKeyException e) {
			return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message", "isbn already exists"));
		}
	}

	@GetMapping
	public List<BookResponseDTO> getAll() {
		// the service already returns DTOs
		return bookService.retrieveAllBooks();
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> getOne (@PathVariable Long id) {
		Book book = bookService.findById(id);

		if (book == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "book not found"));
		}

		return ResponseEntity.ok(new BookResponseDTO(book));
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> update (@PathVariable Long id, @RequestBody Book book) {
		if (bookService.findById(id) == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "book not found"));
		}

		Map<String, String> errors = bookService.validate(book);
		if (!errors.isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
		}

		try {
			Book updated = bookService.update(id, book);
			return ResponseEntity.ok(new BookResponseDTO(updated));
		} catch (DuplicateKeyException e) {
			return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message", "isbn already exists"));
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> delete (@PathVariable Long id) {
		boolean deleted = bookService.delete(id);

		if (!deleted) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "book not found"));
		}

		return ResponseEntity.noContent().build();
	}

	@GetMapping("/search")
	public List<BookResponseDTO> search (@RequestParam String author) {

		List<BookResponseDTO> filteredBooks = null;

		filteredBooks = bookService.retrieveAllBooks().stream()
						// partial match: author contains the search text, ignoring upper/lower case
						.filter(book -> book.getAuthor() != null
						&& book.getAuthor().toLowerCase().contains(author.toLowerCase()))
						// collect into a List<BookResponseDTO>
						.toList();

		return filteredBooks;
	}
}
