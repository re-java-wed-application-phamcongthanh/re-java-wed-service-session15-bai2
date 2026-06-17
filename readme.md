1. CSRF trong Web truyền thống (Session-based) vs REST API (Token-based):

Web truyền thống (Dùng Session & Cookie): Khi bạn đăng nhập web bằng trình duyệt, server sẽ trả về một Cookie (JSESSIONID) để định danh. Trình duyệt có một "tính năng" nguy hiểm: nó sẽ tự động đính kèm Cookie này vào mọi request gửi đến server đó, bất kể request đó xuất phát từ tab nào.

Hacker lợi dụng điều này: Hacker lừa bạn vào trang web độc hại của chúng (VD: trungthuong.com). Trang này chứa một đoạn mã ẩn gửi lệnh POST /chuyen-tien đến ngân hàng của bạn. Vì trình duyệt tự động nhét Cookie ngân hàng của bạn vào, ngân hàng tưởng bạn đang thao tác thật và tiến hành chuyển tiền. Đó chính là tấn công CSRF.

Giải pháp: Web truyền thống sinh ra một "CSRF Token" ngẫu nhiên gắn vào form HTML. Hacker có thể lừa gửi request, nhưng không thể biết Token ngẫu nhiên này là gì, do đó request bị chặn.

REST API (Stateless/Token-based): Mobile App hoặc các ứng dụng frontend hiện đại sử dụng Token (như JWT) lưu ở localStorage hoặc vùng nhớ riêng của app, và tự tay nhét vào header (Authorization: Bearer <token>) cho mỗi request.

Trong mô hình này, không có sự tự động đính kèm Cookie. Nếu hacker lừa người dùng bấm link độc trên Mobile, request bay đi sẽ hoàn toàn trống trơn (không có Token), do đó server sẽ lập tức từ chối với lỗi 401 Unauthorized.

2. Tại sao vô hiệu hóa CSRF mù quáng lại nguy hiểm?
   Nếu hệ thống của bạn là một ứng dụng Web truyền thống (dùng Thymeleaf, JSP) có dùng Form HTML để submit dữ liệu và dùng Session để duy trì đăng nhập, việc bạn gõ .csrf().disable() đồng nghĩa với việc bạn mở toang cánh cửa cho hacker thực hiện kỹ thuật tấn công ở mục 1. Tiền của khách hàng, mật khẩu, thông tin cá nhân có thể bị đổi đi từ một trang web thứ ba mà khách hàng không hề hay biết.

Kết luận: Chỉ được phép tắt CSRF khi hệ thống của bạn là 100% Stateless API (Không dùng Cookie để xác thực).