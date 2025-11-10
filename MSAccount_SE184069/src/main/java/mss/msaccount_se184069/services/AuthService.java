package mss.msaccount_se184069.services;

import jakarta.servlet.http.HttpServletResponse;
import mss.msaccount_se184069.dtos.ApiResponse;
import mss.msaccount_se184069.dtos.LoginRequest;
import mss.msaccount_se184069.dtos.LoginResponse;

public interface AuthService {
    ApiResponse<LoginResponse> login(LoginRequest loginRequest, HttpServletResponse httpResponse);
}
