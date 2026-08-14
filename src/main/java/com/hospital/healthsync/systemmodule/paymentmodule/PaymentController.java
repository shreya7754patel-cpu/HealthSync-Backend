package com.hospital.healthsync.systemmodule.paymentmodule;

import com.hospital.healthsync.systemmodule.paymentmodule.dto.PaymentRequestDto;
import com.hospital.healthsync.systemmodule.paymentmodule.dto.PaymentResponseDto;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    // Create Payment
    @PostMapping
    public ResponseEntity<PaymentResponseDto> createPayment(@Valid @RequestBody PaymentRequestDto requestDto) {

        PaymentResponseDto responseDto = paymentService.createPayment(requestDto);

        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

    // Get All Payments
    @GetMapping
    public ResponseEntity<List<PaymentResponseDto>> getAllPayments() {

        List<PaymentResponseDto> response = paymentService.getAllPayments();

        return ResponseEntity.ok(response);
    }

    // Get Payment By id
    @GetMapping("/{id}")
    public ResponseEntity<PaymentResponseDto> getPaymentById(
            @PathVariable Long id) {

        PaymentResponseDto response = paymentService.getPaymentById(id);

        return ResponseEntity.ok(response);
    }
}