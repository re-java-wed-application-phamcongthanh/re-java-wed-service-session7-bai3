package com.example.fintech.service;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    // Pointcut sẽ móc vào bất kỳ phương thức nào có gắn @RequiresOTP
    @Before("@annotation(com.example.fintech.annotation.RequiresOTP)")
    public void verifyOtpBeforeTransaction(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        String otp = null;

        // Trích xuất tham số OTP từ arguments
        // Dựa vào chữ ký hàm: withdraw(double, String otp), transfer(String toUser, double, String otp)
        // Ta thấy otp luôn là tham số kiểu String ở vị trí cuối cùng.
        for (Object arg : args) {
            if (arg instanceof String) {
                otp = (String) arg; 
            }
        }

        // Bẫy dữ liệu: Hệ thống phải trả về lỗi nếu khách hàng không nhập OTP
        if (otp == null || otp.trim().isEmpty()) {
            throw new IllegalArgumentException("Giao dịch bị từ chối: Mã OTP không được để trống!");
        }

        // Logic verify OTP giả định
        if (!"123456".equals(otp)) {
            throw new SecurityException("Giao dịch bị từ chối: Mã OTP không hợp lệ!");
        }
    }
}
