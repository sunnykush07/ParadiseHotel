package com.project.ParadiseHotel.service.interfac;


import com.project.ParadiseHotel.dto.LoginRequest;
import com.project.ParadiseHotel.dto.Response;
import com.project.ParadiseHotel.entity.User;

public interface IUserService {
    Response register(User user);

    Response login(LoginRequest loginRequest);

    Response getAllUsers();

    Response getUserBookingHistory(String userId);

    Response deleteUser(String userId);

    Response getUserById(String userId);

    Response getMyInfo(String email);

}
