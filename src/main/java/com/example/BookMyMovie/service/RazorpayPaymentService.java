package com.example.BookMyMovie.service;

import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.BookMyMovie.dto.CreateOrderResponseDTO;
import com.example.BookMyMovie.dto.PaymentVerifyRequestDTO;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.Utils;

@Service
public class RazorpayPaymentService {

    @Value("${VITE_RAZORPAY_KEY_ID}")
    private String key;

    @Value("${VITE_RAZORPAY_KEY_SECRET}")
    private String secret;

    public CreateOrderResponseDTO createOrder(Double amountTnRupees, String currency)
            throws RazorpayException, JSONException {

        RazorpayClient razorpayClient = new RazorpayClient(key, secret);

        JSONObject orderRequest = new JSONObject();
        orderRequest.put("amount", amountTnRupees);
        orderRequest.put("currency", currency != null ? currency : "INR");
        orderRequest.put("receipt", "rcpt_" + System.currentTimeMillis());

        Order order = razorpayClient.orders.create(orderRequest);

        return new CreateOrderResponseDTO(
                order.get("id"),
                order.get("amount"),
                order.get("currency"),
                key

        );

    }

    public Boolean verifyPaymentSignature(PaymentVerifyRequestDTO paymentVerifyRequestDTO)
            throws JSONException, RazorpayException {
        JSONObject options = new JSONObject();
        options.put("razorpay_order_id", paymentVerifyRequestDTO.getRazorpayOrderId());
        options.put("razorpay_payment_id", paymentVerifyRequestDTO.getRazorpayPaymentId());
        options.put("razorpay_signature", paymentVerifyRequestDTO.getRazorpaySignature());

        return Utils.verifyPaymentSignature(options, secret);

    }
}
