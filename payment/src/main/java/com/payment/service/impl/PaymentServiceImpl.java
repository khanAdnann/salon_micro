package com.payment.service.impl;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.payment.model.PaymentOrder;
import com.payment.model.PaymentOrderStatus;
import com.payment.model.PaymentMethod;
import com.payment.payload.dto.BookingDto;
import com.payment.payload.dto.UserDto;
import com.payment.payload.response.PaymentLinkResponse;
import com.payment.repository.PaymentRepository;
import com.payment.service.PaymentService;
import com.razorpay.Payment;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentOderRepository;

    @Value("${stripe.api.key}")
    private String stripeSecretKey;

    @Value("${razorpay.api.key}")
    private String razorpayApiKey;

    @Value("${razorpay.api.secret}")
    private String razorpaySecretKey;

    @Override
    public PaymentLinkResponse createOrder(UserDto user, BookingDto booking, PaymentMethod paymentMethod)
            throws RazorpayException, StripeException {

        Long amount = (long) booking.getTotalPrice();

        PaymentOrder paymentOrder = new PaymentOrder();
        paymentOrder.setAmount(amount);
        paymentOrder.setPaymentMethod(paymentMethod);
        paymentOrder.setBookingId(booking.getId());
        paymentOrder.setSalonId(booking.getSalonId());
        paymentOrder.setUserId(user.getId());
        PaymentOrder saveOrder = paymentOderRepository.save(paymentOrder);

        PaymentLinkResponse paymentLinkResponse = new PaymentLinkResponse();

        if (paymentMethod.equals(PaymentMethod.RAZORPAY)) {
            PaymentLink response = createRazorpayPaymentLink(user, saveOrder.getAmount(), saveOrder.getId());
            String payment_link_url = response.get("short_url");
            String getpayment_link_id = response.get("id");

            paymentLinkResponse.setPayment_link_url(payment_link_url);
            paymentLinkResponse.setGetpayment_link_id(getpayment_link_id);

            saveOrder.setPaymentId(getpayment_link_id);
            paymentOderRepository.save(saveOrder);

        } else {
            String payment_link_url = createStripePaymentLink(user, saveOrder.getAmount(), saveOrder.getId());
            paymentLinkResponse.setPayment_link_url(payment_link_url);

        }

        return paymentLinkResponse;
    }

    @Override
    public PaymentOrder getPaymentOrderByOrderId(Long Id) {
        // TODO Auto-generated method stub
        PaymentOrder paymentOrder = paymentOderRepository.findById(Id).orElse(null);
        if (paymentOrder == null) {
            throw new UnsupportedOperationException("Payment order not found");

        }
        return paymentOrder;
    }

    @Override
    public PaymentOrder getPaymentOrderByPaymentId(String paymentId) {
        PaymentOrder paymentOrder = paymentOderRepository.findByPaymentId(paymentId);
        if (paymentOrder == null) {
            throw new UnsupportedOperationException("Unimplemented method 'getPaymentOrder'");
        }
        throw new UnsupportedOperationException("Unimplemented method 'getPaymentOrderByPamnetId'");
    }

    @Override
    public PaymentLink createRazorpayPaymentLink(UserDto user, Long Amount, Long orderId) throws RazorpayException {
        // TODO Auto-generated method stub

        Long amount = Amount * 100;

        RazorpayClient razorpayClient = new RazorpayClient(razorpayApiKey, razorpaySecretKey);

        JSONObject paymentLinkRequest = new JSONObject();
        paymentLinkRequest.put("amount", amount);
        paymentLinkRequest.put("currency", "INR");

        JSONObject customerObject = new JSONObject();
        customerObject.put("name", user.getUsername());
        customerObject.put("email", user.getEmail());

        paymentLinkRequest.put("customer", customerObject);
        JSONObject notify = new JSONObject();
        notify.put("email", true);

        paymentLinkRequest.put("notify", notify);

        paymentLinkRequest.put("reminder_enable", true);
        paymentLinkRequest.put("callback_url", "http://localhost:3000/payment-sucsess/" + orderId);

        paymentLinkRequest.put("callnback_method", "get");

        PaymentLink paymentLink = razorpayClient.paymentLink.create(paymentLinkRequest);
        System.out.println(paymentLink);

        return paymentLink;
    }

    @Override
    public String createStripePaymentLink(UserDto user, Long amount, Long orderId) throws StripeException {
        Stripe.apiKey = stripeSecretKey;

        SessionCreateParams params = SessionCreateParams.builder()
                .addPaymentMethodType(SessionCreateParams.PaymentMethodType.CARD)
                .setMode(SessionCreateParams.Mode.PAYMENT)
                .setSuccessUrl("http://localhost:3000/payment-success/" + orderId)
                .setCancelUrl("http://localhost:3000/payment/cancel")
                .addLineItem(
                        SessionCreateParams.LineItem.builder()
                                .setQuantity(1L)
                                .setPriceData(
                                        SessionCreateParams.LineItem.PriceData.builder()
                                                .setCurrency("usd")
                                                .setUnitAmount(amount * 100)
                                                .setProductData(
                                                        SessionCreateParams.LineItem.PriceData.ProductData.builder()
                                                                .setName("salon appointment booking")
                                                                .build())
                                                .build())
                                .build())
                .build();

        Session Session = com.stripe.model.checkout.Session.create(params);
        return Session.getUrl();
    }

    @Override
    public Boolean proceedPayment(PaymentOrder paymentOrder,
            String paymentId,
            String paymentLinkId) throws RazorpayException {

        if (paymentOrder.getStatus().equals(PaymentOrderStatus.PENDING)) {

            if (paymentOrder.getPaymentMethod().equals(PaymentMethod.RAZORPAY)) {

                RazorpayClient razorpay = new RazorpayClient(razorpayApiKey, razorpaySecretKey);

                Payment payment = razorpay.payments.fetch(paymentId);
                Integer amt = payment.get("amount");
                String status = payment.get("status");

                if (status.equals("captured")) {

                    paymentOrder.setStatus(PaymentOrderStatus.SUCCESS);
                    paymentOderRepository.save(paymentOrder);
                    return true;

                }
                return false;

            } else {
                paymentOrder.setStatus(PaymentOrderStatus.SUCCESS);
                paymentOderRepository.save(paymentOrder);
                return true;

            }

        }
        return false;
    }

}
