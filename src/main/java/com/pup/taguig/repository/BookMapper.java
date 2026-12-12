package com.pup.taguig.repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.pup.taguig.model.Book;

@Mapper
public interface BookMapper {

	int insert (Book book);

	List<Book> findAll ();

	Book findById (Long id);

	Book findByIsbn (String isbn);

	int update (Book book);

	int deleteById (Long id);
}