package com.msn.courier_tracking_management.repository;

import com.msn.courier_tracking_management.entity.ShipmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShipmentRepo extends JpaRepository<ShipmentEntity,Long> {
}
