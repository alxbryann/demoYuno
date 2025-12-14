package com.example.demo.service;

import com.example.demo.entity.Transaction;
import com.example.demo.model.request.StartPaymentDTO;
import com.example.demo.model.response.PaymentStatusDTO;
import com.example.demo.model.response.TransactionTokenDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class PaymentService {

    private List<Transaction> transactions = new ArrayList<>();

    public TransactionTokenDTO startPayment(StartPaymentDTO request) {
        String token = UUID.randomUUID().toString();

        transactions.add(
                new Transaction(
                        token,
                        request.amount(),
                        request.currency(),
                        request.customerId(),
                        "COMPLETED"
                )
        );

        return new TransactionTokenDTO(token);
    }

    public PaymentStatusDTO getStatus(String token){
        for (Transaction transaction : transactions){
            if (transaction.getTransactionId().equals(token)){
                return new PaymentStatusDTO(transaction.getStatus());
            }
        }

        return new PaymentStatusDTO("PENDING");
    }

}
