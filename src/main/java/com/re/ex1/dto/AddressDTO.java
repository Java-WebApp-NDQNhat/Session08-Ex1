package com.re.ex1.dto;

import jakarta.validation.constraints.NotNull;

public class AddressDTO {
    @NotNull(message = "Tên người dùng không được thiếu")
    private String receiverName;

    @NotNull(message = "Địa chỉ không được thiếu")
    private String detailedAddress;

    // getters, setters
}

/*
sửa lại:
public class AddressDTO {
    @NotBlank(message = "Tên người dùng không được thiếu")
    private String receiverName;

    @NotBlank(message = "Địa chỉ không được thiếu")
    private String detailedAddress;

    // getters, setters
}
* */


