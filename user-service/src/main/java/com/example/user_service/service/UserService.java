package com.example.user_service.service;

import com.example.user_service.dto.RegisterRequest;
import com.example.user_service.dto.RegisterResponse;
import com.example.user_service.dto.LoginRequest;
import com.example.user_service.dto.LoginResponse;
import com.example.user_service.model.User;
import com.example.user_service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.util.regex.Pattern;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // Regex pattern for email validation
    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@(.+)$";
    private static final Pattern emailPattern = Pattern.compile(EMAIL_REGEX);

    public RegisterResponse register(RegisterRequest request) {
        RegisterResponse response = new RegisterResponse();

        // Validation 1: Check empty fields
        if (request.getUsername() == null || request.getUsername().trim().isEmpty()) {
            response.setSuccess(false);
            response.setMessage("Tên đăng nhập không được để trống");
            return response;
        }

        if (request.getEmail() == null || request.getEmail().trim().isEmpty()) {
            response.setSuccess(false);
            response.setMessage("Email không được để trống");
            return response;
        }

        if (request.getPassword() == null || request.getPassword().trim().isEmpty()) {
            response.setSuccess(false);
            response.setMessage("Mật khẩu không được để trống");
            return response;
        }

        // Validation 2: Check password length
        if (request.getPassword().length() < 6) {
            response.setSuccess(false);
            response.setMessage("Mật khẩu phải tối thiểu 6 ký tự");
            return response;
        }

        // Validation 3: Check confirm password
        if (!request.getPassword().equals(request.getConfirmPassword())) {
            response.setSuccess(false);
            response.setMessage("Mật khẩu xác nhận không khớp");
            return response;
        }

        // Validation 4: Check email format
        if (!emailPattern.matcher(request.getEmail()).matches()) {
            response.setSuccess(false);
            response.setMessage("Email không hợp lệ");
            return response;
        }

        // Validation 5: Check username already exists
        if (userRepository.existsByUsername(request.getUsername())) {
            response.setSuccess(false);
            response.setMessage("Tên đăng nhập đã được sử dụng");
            return response;
        }

        // Validation 6: Check email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            response.setSuccess(false);
            response.setMessage("Email đã được sử dụng");
            return response;
        }

        // Validation 7: Check username length
        if (request.getUsername().length() < 3) {
            response.setSuccess(false);
            response.setMessage("Tên đăng nhập phải tối thiểu 3 ký tự");
            return response;
        }

        // All validations passed, create new user
        try {
            User newUser = new User();
            newUser.setUsername(request.getUsername());
            newUser.setEmail(request.getEmail());
            newUser.setPassword(passwordEncoder.encode(request.getPassword()));
            newUser.setFullName(request.getFullName() != null ? request.getFullName() : "");
            newUser.setPhoneNumber(request.getPhoneNumber() != null ? request.getPhoneNumber() : "");

            userRepository.save(newUser);

            response.setSuccess(true);
            response.setMessage("Đăng ký thành công");
            return response;
        } catch (Exception e) {
            response.setSuccess(false);
            response.setMessage("Lỗi khi tạo tài khoản: " + e.getMessage());
            return response;
        }
    }

    public LoginResponse login(LoginRequest request) {
        LoginResponse response = new LoginResponse();

        // Validation 1: Check empty fields
        if (request.getUsername() == null || request.getUsername().trim().isEmpty()) {
            response.setSuccess(false);
            response.setMessage("Tên đăng nhập không được để trống");
            return response;
        }

        if (request.getPassword() == null || request.getPassword().trim().isEmpty()) {
            response.setSuccess(false);
            response.setMessage("Mật khẩu không được để trống");
            return response;
        }

        // Find user by username
        Optional<User> userOptional = userRepository.findByUsername(request.getUsername());

        if (!userOptional.isPresent()) {
            response.setSuccess(false);
            response.setMessage("Tên đăng nhập hoặc mật khẩu không chính xác");
            return response;
        }

        User user = userOptional.get();

        // Verify password
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            response.setSuccess(false);
            response.setMessage("Tên đăng nhập hoặc mật khẩu không chính xác");
            return response;
        }

        // Login successful
        response.setSuccess(true);
        response.setMessage("Đăng nhập thành công");
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        response.setFullName(user.getFullName());

        return response;
    }

    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}
