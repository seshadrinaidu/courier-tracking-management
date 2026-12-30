package com.msn.courier_tracking_management.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "shipments")
@Setter
@Getter
public class ShipmentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long shipmentId;
    private String trackingNumber;
    private String senderName;
    private String receiverName;
    private String sourceCity;
    private String destinationCity;
    private Double shipmentWeight;
    private LocalDate dispatchDate;
    private String deliveryStatus;
}
