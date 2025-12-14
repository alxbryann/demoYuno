package com.example.demo.controller;

import com.example.demo.model.request.StartPaymentDTO;
import com.example.demo.model.response.PaymentStatusDTO;
import com.example.demo.model.response.TransactionTokenDTO;
import com.example.demo.service.PaymentService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.io.IOException;

@RestController
@RequestMapping("/api/payments")
@Tag(name = "Payment", description = "Yuno Mockup Backend")
public class PaymentController {
    private final String FILE_PATH = "data/YUNOTOKENMOCK.json";
    private final ObjectMapper objectMapper = new ObjectMapper();

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @Operation(summary = "Start a payment", description = "Initiates a new payment process and return the token of the transaction")
    @PostMapping("/start")
    public ResponseEntity<TransactionTokenDTO> startPayment(@RequestBody StartPaymentDTO request) {
        return ResponseEntity.ok().body(paymentService.startPayment(request));
    }

    @Operation(summary = "Check payment status", description = "Retrieves the current status of a payment")
    @GetMapping("/status/{paymentId}")
    public ResponseEntity<PaymentStatusDTO> checkStatus(@PathVariable String paymentId) {
        return ResponseEntity.ok(paymentService.getStatus(paymentId));
    }

    @Operation(summary = "Get payment style", description = "Retrieves the styling configuration for the payment interface")
    @GetMapping("/style/{publicKey}")
    public ResponseEntity<String> getStyle(@PathVariable String publicKey) {
        File file = new File(FILE_PATH);

        if (!file.exists()) {
            return new ResponseEntity<>("El archivo JSON de estilo no se encontró en: " + FILE_PATH, HttpStatus.NOT_FOUND);
        }

        try {
            String jsonContent = objectMapper.readTree(file).toPrettyString();
            return new ResponseEntity<>(jsonContent, HttpStatus.OK);
        } catch (IOException e) {
            e.printStackTrace();
            return new ResponseEntity<>("Error al leer el archivo JSON: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Operation(summary = "Save JSON to render the UI", description = "Save the JSON about the specs of the config of the UI element")
    @PostMapping("/style")
    public ResponseEntity<String> createStyle(@RequestHeader("YUNO") String token, @RequestBody String json){
        try {
            JsonNode jsonNode = objectMapper.readTree(json);

            File file = new File(FILE_PATH);
            file.getParentFile().mkdirs();

            objectMapper.writerWithDefaultPrettyPrinter().writeValue(file, jsonNode);

            return new ResponseEntity<>("Estilo guardado correctamente en: " + FILE_PATH, HttpStatus.CREATED);
        } catch (IOException e) {
            e.printStackTrace();
            return new ResponseEntity<>("Error al procesar el JSON o al escribir en el archivo.", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
