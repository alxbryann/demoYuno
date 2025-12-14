package com.example.demo.service;

import com.example.demo.entity.Transaction;
import com.example.demo.model.request.StartPaymentDTO;
import com.example.demo.model.response.PaymentStatusDTO;
import com.example.demo.model.response.TransactionTokenDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class PaymentService {

    private List<Transaction> transactions = new ArrayList<>();

    private enum Status {
        COMPLETED,
        PENDING,
        FAILED
    }

    private static Status generarStatus() {
        Status[] values = Status.values();
        return values[ThreadLocalRandom.current().nextInt(values.length)];
    }

    public TransactionTokenDTO startPayment(StartPaymentDTO request) {
        String token = UUID.randomUUID().toString();

        transactions.add(
                new Transaction(
                        token,
                        request.amount(),
                        request.currency(),
                        request.customerId(),
                        generarStatus().name()
                )
        );

        try {
            long sleepTime = ThreadLocalRandom.current().nextLong(1, 11) * 1000;
            Thread.sleep(sleepTime);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return new TransactionTokenDTO(token);
    }

    public PaymentStatusDTO getStatus(String token){
        try {
            long sleepTime = ThreadLocalRandom.current().nextLong(1, 11) * 1000;
            Thread.sleep(sleepTime);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        for (Transaction transaction : transactions){
            if (transaction.getTransactionId().equals(token)){
                return new PaymentStatusDTO(transaction.getStatus());
            }
        }

        return new PaymentStatusDTO("PENDING");
    }

}
