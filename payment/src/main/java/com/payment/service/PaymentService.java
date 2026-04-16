package com.payment.service;

import com.payment.model.PaymentOrder;

import org.springframework.stereotype.Service;

import com.payment.model.PaymentMethod;
import com.payment.payload.dto.BookingDto;
import com.payment.payload.dto.UserDto;
import com.payment.payload.response.PaymentLinkResponse;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayException;
import com.stripe.exception.StripeException;



public interface PaymentService {

    PaymentLinkResponse createOrder(UserDto user, BookingDto booking, PaymentMethod paymentMethod) throws RazorpayException, StripeException;

    PaymentOrder getPaymentOrderByOrderId(Long Id);

    PaymentOrder getPaymentOrderByPaymentId(String paymentId);

    PaymentLink createRazorpayPaymentLink(UserDto user,
            Long amount,
            Long orderId) throws RazorpayException;

    String createStripePaymentLink(UserDto user,
            Long amount,
            Long orderId) throws RazorpayException, StripeException;


     static PaymentMethod getPaymentMethod(String paymentMethod) throws StripeException {
        return null;
             
     }

     Boolean proceedPayment(PaymentOrder paymentOrder, String paymentId, String paymentLinkId) throws RazorpayException;       
}
