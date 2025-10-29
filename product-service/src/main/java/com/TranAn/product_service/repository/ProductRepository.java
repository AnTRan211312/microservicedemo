package com.TranAn.product_service.repository;

import com.TranAn.product_service.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;


public interface ProductRepository extends MongoRepository<Product, String> {

}
