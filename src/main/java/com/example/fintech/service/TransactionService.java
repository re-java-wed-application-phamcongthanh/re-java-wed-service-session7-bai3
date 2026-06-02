package com.example.fintech.service;

import com.example.fintech.annotation.RequiresOTP;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    @RequiresOTP
    public String withdraw(double amount, String otp) {
        // Không còn logic kiểm tra OTP bị lặp lại ở đây nữa
        return "Rút tiền thành công";
    }

    @RequiresOTP
    public String transfer(String toUser, double amount, String otp) {
        // Logic kiểm tra OTP đã được đẩy hoàn toàn ra Aspect
        return "Chuyển khoản thành công";
    }

    // Phương thức này KHÔNG bị chặn kiểm tra OTP
    public String getBalance() {
        return "Số dư của bạn là 10.000.000 VNĐ";
    }
}
