package com.bhaisalon.serviceImpl;

import org.jvnet.hk2.annotations.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class KeyCloakService {

    private static final String KEYCLOAK_BASE_URL = "http://localhost:8080";

private static final String KEYCLOAK_ADMIN_API =
        KEYCLOAK_BASE_URL + "/admin/realms/master/users";

private static final String TOKEN_URL =
        KEYCLOAK_BASE_URL + "/realms/master/protocol/openid-connect/token";

private static final String CLIENT_ID = "salon-booking-client";

private static final String CLIENT_SECRET = "mxfd4a2eT190Kzwhgylk693TwGOQMBVx";

private static final String GRANT_TYPE = "password";

private static final String SCOPE = "openid profile email";

private static final String USERNAME = "admin";

private static final String PASSWORD = "admin";

private static final String clientId = "52ec6ba9-e4c9-4d43-b54a-37151a9cf830";




}
