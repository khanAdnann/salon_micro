package com.payment.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.payment.model.PaymentOrder;
import com.payment.payload.dto.BookingDto;
import com.payment.payload.dto.UserDto;
import com.payment.payload.response.PaymentLinkResponse;
import com.payment.service.PaymentService;
import com.razorpay.RazorpayException;
import com.stripe.exception.StripeException;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/create")
    public ResponseEntity<PaymentLinkResponse> createPaymentLink(
            @RequestBody BookingDto booking, @RequestParam("paymentMethod") String paymentMethod)
            throws RazorpayException, StripeException {

        UserDto user = new UserDto();

        user.setEmail("adnan");
        ;
        user.setId(1L);
        user.setUsername("Adnan");

        PaymentLinkResponse paymentLinkResponse = paymentService.createOrder(user, booking,
                PaymentService.getPaymentMethod(paymentMethod));

        return ResponseEntity.ok(paymentLinkResponse);
    }

    @GetMapping("/{paymentOrderId}")
    public ResponseEntity<PaymentOrder> getPaymentOrderById(
            @PathVariable Long paymentOrderId) throws Exception {

        PaymentOrder res = paymentService.getPaymentOrderByOrderId(paymentOrderId);

        return ResponseEntity.ok(res);
    }

    @PatchMapping("/proceed")
    public ResponseEntity<Boolean> proceedPayment(
            @RequestParam String paymentId,
            @RequestParam String paymentLinkId) throws Exception {

        PaymentOrder paymentOrder = paymentService.getPaymentOrderByPaymentId(paymentLinkId);

        Boolean res = paymentService.proceedPayment(
                paymentOrder,
                paymentId,
                paymentLinkId);

        return ResponseEntity.ok(res);
    }

}
