package com.TranAn.order_service.repository;

import com.TranAn.order_service.model.Order;
import org.springframework.data.repository.CrudRepository;

public interface OrderRepository extends CrudRepository<Order,Long> {
}
