package com.msn.courier_tracking_management.controller;

import com.msn.courier_tracking_management.entity.ShipmentEntity;
import com.msn.courier_tracking_management.service.ShipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
// BASE : http://localhost:8431/shipments
@RequestMapping("/shipments")
public class ShipmentController {

    @Autowired
    ShipmentService shipmentService;

    // POST : http://localhost:8431/shipments
    @PostMapping
    ShipmentEntity createShipment(@RequestBody ShipmentEntity shipmentEntity) {
        return shipmentService.createShipment(shipmentEntity);
    }

    // GET : http://localhost:8431/shipments
    @GetMapping
    List<ShipmentEntity> getAllShipments() {
        return shipmentService.getAllShipments();
    }

    // GET : http://localhost:8431/shipments/getShipmentById/{id}
    @GetMapping("/getShipmentById/{id}")
    ShipmentEntity getShipmentById(@PathVariable("id") Long shipmentId) {
        return shipmentService.getShipmentById(shipmentId);
    }

    // PUT : http://localhost:8431/shipments/updateShipmentById/{id}
    @PutMapping("/updateShipmentById/{id}")
    ShipmentEntity updateShipmentById(@PathVariable("id") Long shipmentId, @RequestBody ShipmentEntity shipmentEntity) {
        return shipmentService.updateShipmentById(shipmentEntity, shipmentId);
    }

    // DELETE : http://localhost:8431/shipments/deleteShipmentById/{id}
    @DeleteMapping("/deleteShipmentById/{id}")
    String deleteShipmentById(@PathVariable("id") Long shipmentId) {
        shipmentService.deleteShipmentById(shipmentId);
        return "Courier Shipment with Id " + shipmentId + " has removed";
    }
}
