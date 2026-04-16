package org.example.session09b2.controller;

public class P1 {
    // Luồng chạy thực tế (khách truy cập lần đầu)
    //User chưa từng vào web
    //Browser không có cookie guest_name
    //Request gửi lên server
    //Spring cố inject:
    //guest_name → KHÔNG TỒN TẠI
    //Spring ném exception ngay lập tức:
    //MissingRequestCookieException
    //HTTP 400 Bad Request
    // if(guest_name== null) vô dụng vì method ko bao giờ đc gọi
    // spring dừng ở bước binding parameter
}
