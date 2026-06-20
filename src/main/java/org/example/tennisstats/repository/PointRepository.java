package org.example.tennisstats.repository;

import org.example.tennisstats.model.Point;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PointRepository extends MongoRepository<Point, String> {
}
