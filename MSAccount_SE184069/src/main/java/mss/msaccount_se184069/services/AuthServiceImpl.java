package mss.msaccount_se184069.services;

import jakarta.servlet.http.HttpServletResponse;
import mss.msaccount_se184069.dtos.ApiResponse;
import mss.msaccount_se184069.dtos.LoginRequest;
import mss.msaccount_se184069.dtos.LoginResponse;
import mss.msaccount_se184069.pojos.SystemAccounts;
import mss.msaccount_se184069.repositories.SystemAccountRepository;
import mss.msaccount_se184069.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    @Autowired
    private SystemAccountRepository systemAccountRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public ApiResponse<LoginResponse> login(LoginRequest loginRequest, HttpServletResponse httpResponse) {
        SystemAccounts account = systemAccountRepository.findByEmail(loginRequest.getEmail());
        if (account == null) {
            return ApiResponse.error(401, "Wrong Password or Email");
        }
        if (account.getPassword().equals(loginRequest.getPassword()) && account.isActive()) {
            String token = jwtUtil.generateToken(account.getEmail(), account.getRole());
            LoginResponse response = new LoginResponse(token);
            return ApiResponse.ok(response , "Login successful");
        } else {
            return ApiResponse.error(401, "Wrong Password or Email");
        }
    }
}
