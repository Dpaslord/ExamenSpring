package org.example.examenspringboot.repository;

import org.example.examenspringboot.model.UsersDB;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends MongoRepository<UsersDB,String> {

    Optional<UsersDB> findUsersDBByEmail(String email);


}
