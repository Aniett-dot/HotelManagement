package com.hotelmanagement.service.abstractions;

import com.hotelmanagement.request.PasswordUpdateRequest;
import com.hotelmanagement.response.UserResponse;

public interface UserService {
    UserResponse getUserInfo();
    void deleteUser();
    void updatePassword(PasswordUpdateRequest passwordUpdateRequest);
}
