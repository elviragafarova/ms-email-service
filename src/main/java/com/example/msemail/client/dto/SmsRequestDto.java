package com.example.msemail.client.dto;

import lombok.*;

@AllArgsConstructor
@Getter
@Setter
public class SmsRequestDto {
    private String text;
    private String phoneNumber;
}
