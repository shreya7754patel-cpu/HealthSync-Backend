package com.hospital.healthsync.systemmodule.paymentmodule;

import com.hospital.healthsync.systemmodule.appointmentmodule.AppointmentEntity;
import com.hospital.healthsync.systemmodule.appointmentmodule.AppointmentRepository;
import com.hospital.healthsync.systemmodule.exception.ResourceNotFoundException;
import com.hospital.healthsync.systemmodule.paymentmodule.dto.PaymentRequestDto;
import com.hospital.healthsync.systemmodule.paymentmodule.dto.PaymentResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    // Create Payment
    public PaymentResponseDto createPayment(PaymentRequestDto requestDto) {

        AppointmentEntity appointment = appointmentRepository.findById(requestDto.getAppointmentId())
                .orElseThrow(() ->
                         new ResourceNotFoundException("Appointment not found with id : " + requestDto.getAppointmentId()));

        PaymentEntity payment = new PaymentEntity();

        payment.setAmount(requestDto.getAmount());
        payment.setPaymentMethod(requestDto.getPaymentMethod());
        payment.setPaymentStatus(requestDto.getPaymentStatus());
        payment.setPaymentDate(requestDto.getPaymentDate());





        // Generate Transaction ID
        payment.setTransactionId(
                "TXN" + UUID.randomUUID()
                        .toString()
                        .replace("-", "")
                        .substring(0, 8)
                        .toUpperCase());

        payment.setAppointment(appointment);

        PaymentEntity savedPayment = paymentRepository.save(payment);

        return mapToResponse(savedPayment);
    }

    // Get All Payments
    public List<PaymentResponseDto> getAllPayments() {

        return paymentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // Get Payment By id
    public PaymentResponseDto getPaymentById(Long id) {

        PaymentEntity payment = paymentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Payment not found with id : " + id));

        return mapToResponse(payment);
    }

    // Entity -> Response DTO
    private PaymentResponseDto mapToResponse(PaymentEntity payment) {

        PaymentResponseDto responseDto = new PaymentResponseDto();

        responseDto.setId(payment.getId());
        responseDto.setAmount(payment.getAmount());
        responseDto.setPaymentMethod(payment.getPaymentMethod());
        responseDto.setPaymentStatus(payment.getPaymentStatus());
        responseDto.setTransactionId(payment.getTransactionId());
        responseDto.setPaymentDate(payment.getPaymentDate());

        if (payment.getAppointment() != null) {
            responseDto.setAppointmentId(payment.getAppointment().getId());
        }

        return responseDto;
    }
}