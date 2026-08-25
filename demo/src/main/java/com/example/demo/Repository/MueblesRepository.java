package com.example.demo.Repository;

import com.example.demo.Model.Muebles;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MueblesRepository extends MongoRepository<Muebles, String> {}

