package com.example.xuong2.repo;

import com.example.xuong2.model.User;
import org.springframework.data.repository.CrudRepository;

public interface UserRepo extends CrudRepository<User, String> {

}
