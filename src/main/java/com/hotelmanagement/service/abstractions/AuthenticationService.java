package com.hotelmanagement.service.abstractions;

import com.hotelmanagement.request.AuthenticationRequest;
import com.hotelmanagement.request.RegisterRequest;
import com.hotelmanagement.response.AuthenticationResponse;

public interface AuthenticationService {
    void register(RegisterRequest input) throws Exception;
    AuthenticationResponse login(AuthenticationRequest request);
}
