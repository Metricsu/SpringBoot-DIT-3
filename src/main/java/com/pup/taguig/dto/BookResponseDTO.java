package com.pup.taguig.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Period;

import com.pup.taguig.model.Book;

public class BookResponseDTO {

	private Long id;
	private String isbn;
	private String title;
	private String author;
	private BigDecimal price;
	private LocalDate publishedOn;
	private Integer quantity;
	private Integer yearsSincePublished;

	public BookResponseDTO (Book book) {
		this.id = book.getId();
		this.isbn = book.getIsbn();
		this.title = book.getTitle();
		this.author = book.getAuthor();
		this.price = book.getPrice();
		this.publishedOn = book.getPublishedOn();
		this.quantity = book.getQuantity();

		if (book.getPublishedOn() != null) {
			this.yearsSincePublished = Period.between(book.getPublishedOn(), LocalDate.now()).getYears();
		}
	}

	public Long getId() {
		return id;
	}

	public String getIsbn() {
		return isbn;
	}

	public String getTitle() {
		return title;
	}

	public String getAuthor() {
		return author;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public LocalDate getPublishedOn() {
		return publishedOn;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public Integer getYearsSincePublished() {
		return yearsSincePublished;
	}
}
