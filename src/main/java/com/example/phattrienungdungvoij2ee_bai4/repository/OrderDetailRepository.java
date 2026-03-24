package com.example.phattrienungdungvoij2ee_bai4.repository;

import com.example.phattrienungdungvoij2ee_bai4.model.OrderDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderDetailRepository extends JpaRepository<OrderDetail, Long> {
}
