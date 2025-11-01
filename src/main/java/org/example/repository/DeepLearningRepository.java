package org.example.repository;


import org.example.model.DeepLearning;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeepLearningRepository extends MongoRepository<DeepLearning, Long> {
}