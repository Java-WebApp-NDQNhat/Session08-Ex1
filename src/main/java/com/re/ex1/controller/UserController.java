package com.re.ex1.controller;

import com.re.ex1.dto.AddressDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api/address")
public class UserController {

    @PostMapping("/update")
    public ResponseEntity<String> updateAddress(@RequestBody AddressDTO addressDTO) {
        // logic luu db
        return ResponseEntity.ok("Cập nhật địa chỉ thành công");
    }
}

/*
* Hãy giải thích ngắn gọn tại sao đoạn code trên lại gây ra 2 lỗi: (1) Lọt khoảng trắng
* vào Database và (2) Không chặn được request từ Postman gây lỗi 500?
*
* - Lỗi (1) lọt khoảng trắng là do chưa chuẩn hóa dữ liệu loại bỏ khoảng trắng trim() trước
* khi lưu vào db và ràng buốc đang là not null nên vẫn chấp nhận khoảng trắng.
* - lỗi (2) là do thiếu @Valid trước tham số dto trong controller
*
* sửa lại:
*
@Controller
@RequestMapping("/api/address")
public class UserController {

    @PostMapping("/update")
    public ResponseEntity<String> updateAddress(@Valid @RequestBody AddressDTO addressDTO) {
        // chuẩn hóa trước khi lưu: trim(),...
        // logic luu db
        return ResponseEntity.ok("Cập nhật địa chỉ thành công");
    }
}
* */
