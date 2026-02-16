package com.example.paymentgatewayservice.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class PaymentGateway {

    @Id
    private String upiId;

    private String QrCode;

    private String 
}
