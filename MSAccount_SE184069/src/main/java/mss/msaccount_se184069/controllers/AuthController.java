package mss.msaccount_se184069.controllers;

import jakarta.servlet.http.HttpServletResponse;
import mss.msaccount_se184069.dtos.ApiResponse;
import mss.msaccount_se184069.dtos.LoginRequest;
import mss.msaccount_se184069.dtos.LoginResponse;
import mss.msaccount_se184069.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@RequestBody LoginRequest loginRequest, HttpServletResponse httpResponse) {
        ApiResponse<LoginResponse> apiResponse = authService.login(loginRequest, httpResponse);
        if(apiResponse.getCode() == 200) {
            return ResponseEntity.ok(apiResponse);
        } else {
            return ResponseEntity.status(401).body(apiResponse);
        }
    }
}
