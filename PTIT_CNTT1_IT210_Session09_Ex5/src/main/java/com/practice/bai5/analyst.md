Sơ đồ luồng hoạt động (Data Flow)
Khi người dùng truy cập hoặc nhấn nút đổi ngôn ngữ:

Client gửi Request kèm tham số (ví dụ: ?lang=jp).

LocaleChangeInterceptor (Bộ đánh chặn): "Đánh chặn" Request, kiểm tra tham số lang. Nếu tìm thấy, nó sẽ trích xuất mã ngôn ngữ.

LocaleResolver (Bộ phân giải): Tiếp nhận mã ngôn ngữ từ Interceptor và tiến hành lưu trữ vào trình duyệt của khách hàng.

ResourceBundleMessageSource: Tìm kiếm file .properties tương ứng với Locale đó để lấy nội dung dịch.

Thymeleaf View: Render trang HTML duy nhất, thay thế các placeholder #{...} bằng nội dung thực tế.

Quyết định bộ lưu trữ: Session hay Cookie?
Lựa chọn: CookieLocaleResolver.

Lý do: Yêu cầu số 2 của Sếp là "Hôm sau vào lại vẫn phải tự biết".

SessionLocaleResolver sẽ bị xóa sạch ngay khi khách tắt trình duyệt.

CookieLocaleResolver ghi dữ liệu trực tiếp xuống máy khách, cho phép chúng ta đặt thời gian sống (ví dụ: 1 năm), đáp ứng hoàn hảo yêu cầu ghi nhớ lâu dài.