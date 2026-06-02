### Phân tích: Bảo mật động bằng Custom Annotation

**1. Định nghĩa Input/Output:**
- **Input**: Các phương thức giao dịch nhạy cảm sẽ nhận vào các tham số nghiệp vụ (ví dụ: `amount`, `toUser`) và tham số `otp` (kiểu `String`).
- **Output**: 
  - Trả về thông báo thành công nếu OTP hợp lệ và nghiệp vụ hoàn tất.
  - Ném ra Exception (ném ra lỗi) nếu vi phạm bẫy dữ liệu (OTP rỗng/null) hoặc OTP không đúng, ngay lập tức chặt đứt luồng thực thi của phương thức giao dịch.

**2. Tại sao dùng Custom Annotation tối ưu hơn việc dùng Pointcut quét theo tên hàm?**
- **Độ chính xác và tường minh (Declarative vs Implicit)**: Việc quét theo tên hàm (ví dụ: `execution(* *.*.withdraw*(..))`) phụ thuộc hoàn toàn vào quy ước đặt tên (Naming convention). Điều này dễ sinh ra lỗi "false positive" (nhầm lẫn phương thức trùng tên nhưng không cần bảo mật) hoặc "false negative" (có hàm cần bảo mật nhưng DEV lại lỡ đặt tên khác với quy ước). Trong khi đó, việc dùng `@RequiresOTP` mang tính "khai báo" rõ ràng, bất cứ hàm nào cần bảo mật DEV chỉ việc gắn Annotation lên là xong, vừa trực quan vừa tránh sai sót.
- **Tính đóng gói và dễ bảo trì**: Code trở nên linh hoạt hơn. Khi nghiệp vụ thay đổi, ta có thể tự do đổi tên phương thức mà không sợ Pointcut bị "gãy".
