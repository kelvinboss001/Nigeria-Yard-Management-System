package com.nigerianyard.data.repositories;

import com.nigerianyard.data.models.Payment;

import java.util.ArrayList;
import java.util.List;

public class PaymentRepository {

    private List<Payment> payments = new ArrayList<>();

    public Payment save(Payment payment) {
        payments.add(payment);
        return payment;
    }

    public void delete(String paymentId) {
        for (int index = 0; index < payments.size(); index++) {
            if (payments.get(index).getId().equals(paymentId)) {
                payments.remove(index);
                break;
            }
        }
    }

    public void delete(Payment payment) {
        payments.remove(payment);
    }

    public long count() {
        return payments.size();
    }

    public Payment findById(String paymentId) {
        for (Payment payment : payments) {
            if (payment.getId().equals(paymentId)) {
                return payment;
            }
        }
        return null;
    }

    public List<Payment> findAll() {
        return payments;
    }

    public void deleteAll() {
        payments.clear();
    }
}