package com.payment.payload.response;

import lombok.Data;

@Data
public class PaymentLinkResponse {

    private String payment_link_url;
    private String getpayment_link_id;
}
