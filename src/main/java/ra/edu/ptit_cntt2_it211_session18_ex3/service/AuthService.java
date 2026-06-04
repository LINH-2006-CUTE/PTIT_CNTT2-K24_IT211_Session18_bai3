package ra.edu.ptit_cntt2_it211_session18_ex3.service;

import ra.edu.ptit_cntt2_it211_session18_ex3.model.dto.request.LoginRequest;
import ra.edu.ptit_cntt2_it211_session18_ex3.model.dto.request.RegisterRequest;
import ra.edu.ptit_cntt2_it211_session18_ex3.model.dto.response.AuthResponse;

public interface AuthService {
    String register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
}
