package com.msn.courier_tracking_management.service;

import com.msn.courier_tracking_management.entity.ShipmentEntity;
import com.msn.courier_tracking_management.repository.ShipmentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShipmentServiceImpl implements ShipmentService{
    @Autowired
    ShipmentRepo shipmentRepo;
    @Override
    public ShipmentEntity createShipment(ShipmentEntity shipmentEntity) {
        return shipmentRepo.save(shipmentEntity);
    }

    @Override
    public List<ShipmentEntity> getAllShipments() {
        return shipmentRepo.findAll();
    }

    @Override
    public ShipmentEntity getShipmentById(Long shipmentId) {
        return shipmentRepo.findById(shipmentId).get();
    }

    @Override
    public ShipmentEntity updateShipmentById(ShipmentEntity shipmentEntity, Long shipmentId) {
        ShipmentEntity existingShipment = getShipmentById(shipmentId);
        existingShipment.setTrackingNumber(shipmentEntity.getTrackingNumber());
        existingShipment.setSenderName(shipmentEntity.getSenderName());
        existingShipment.setReceiverName(shipmentEntity.getReceiverName());
        existingShipment.setSourceCity(shipmentEntity.getSourceCity());
        existingShipment.setDestinationCity(shipmentEntity.getDestinationCity());
        existingShipment.setShipmentWeight(shipmentEntity.getShipmentWeight());
        existingShipment.setDispatchDate(shipmentEntity.getDispatchDate());
        existingShipment.setDeliveryStatus(shipmentEntity.getDeliveryStatus());
        return shipmentRepo.save(existingShipment);
    }
    @Override
    public void deleteShipmentById(Long shipmentId) {
        shipmentRepo.deleteById(shipmentId);

    }
}
