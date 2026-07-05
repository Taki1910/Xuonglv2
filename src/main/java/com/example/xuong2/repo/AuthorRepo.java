package com.example.xuong2.repo;

import com.example.xuong2.model.Author;
import org.springframework.data.repository.CrudRepository;

public interface AuthorRepo extends CrudRepository<Author, String> {
}
