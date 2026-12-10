package com.example.waimai.repository;

import com.example.waimai.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, String> {
    List<Order> findByUidOrderByOrderTimeDesc(String uid);
    List<Order> findByOstateOrderByOrderTimeDesc(String ostate);

    // 乐观锁：只有状态是"商家已出餐"且骑手为空的订单才能抢到
    @Transactional
    @Modifying
    @Query("update Order o set o.rid = :rid, o.ostate = '骑手已接单' " +
            "where o.oid = :oid and o.rid is null and o.ostate = '商家已出餐'")
    int grabOrder(@Param("oid") String oid, @Param("rid") String rid);
}