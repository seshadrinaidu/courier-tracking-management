package com.msn.courier_tracking_management.service;

import com.msn.courier_tracking_management.entity.ShipmentEntity;

import java.util.List;

public interface ShipmentService {
    ShipmentEntity createShipment(ShipmentEntity shipmentEntity);
    List<ShipmentEntity> getAllShipments();
    ShipmentEntity getShipmentById(Long shipmentId);
    ShipmentEntity updateShipmentById(ShipmentEntity shipmentEntity, Long shipmentId);
    void deleteShipmentById(Long shipmentId);
}
