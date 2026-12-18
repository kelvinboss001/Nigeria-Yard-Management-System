package com.nigerianyard.services;

import com.nigerianyard.data.models.Payment;
import com.nigerianyard.data.repositories.PaymentRepository;

import java.util.List;

public class PaymentService {

    private PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public Payment recordPayment(Payment payment) {
        return paymentRepository.save(payment);
    }

    public Payment findPaymentById(String paymentId) {
        return paymentRepository.findById(paymentId);
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public void deletePayment(String paymentId) {
        paymentRepository.delete(paymentId);
    }

    public void deletePayment(Payment payment) {
        paymentRepository.delete(payment);
    }

    public long countPayments() {
        return paymentRepository.count();
    }

    public void deleteAllPayments() {
        paymentRepository.deleteAll();
    }
}