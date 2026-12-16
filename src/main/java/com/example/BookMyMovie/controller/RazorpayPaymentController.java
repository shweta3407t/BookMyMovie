package com.example.BookMyMovie.controller;

import java.util.Map;

import org.json.JSONException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.BookMyMovie.dto.CreateOrderResponseDTO;
import com.example.BookMyMovie.dto.PaymentVerifyRequestDTO;
import com.example.BookMyMovie.service.RazorpayPaymentService;
import com.razorpay.RazorpayException;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin(origins = "*")
public class RazorpayPaymentController {

    @Autowired
    public RazorpayPaymentService RazorpayPaymentService;

    @PostMapping("/create-order")
    public ResponseEntity<?> payment(@RequestParam Double amount, String currency, Long seatId)
            throws RazorpayException, JSONException {
        System.out.println("enter create onject controller ");
        CreateOrderResponseDTO response = RazorpayPaymentService.createOrder(seatId, amount, currency);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/verify")
    public ResponseEntity<?> verifyPayment(@RequestBody PaymentVerifyRequestDTO paymentVerifyRequestDTO)
            throws JSONException, RazorpayException {
        try {
            Boolean isValid = RazorpayPaymentService.verifyPaymentSignature(paymentVerifyRequestDTO);
            if (isValid) {
                return ResponseEntity.ok(Map.of(
                        "status", "SUCCESS",
                        "message", "Payment verified successfully",
                        "paymentId", paymentVerifyRequestDTO.getRazorpayPaymentId()));
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(Map.of("status", "FAILED", "message", "Invalid payment signature"));
            }

        } catch (RazorpayException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Verification error: " + e.getMessage()));
        }
    }
}
