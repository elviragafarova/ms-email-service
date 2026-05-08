package com.example.msemail.dto;

import com.example.msemail.enums.PosType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class PosOrderRequestDto {
    private Integer posCount;
    private PosType posType;
    private String customerName;
    private  String customerPhoneNumber;

    @Override
    public String toString() {
        return "PosOrderRequestDto{" +
                "posCount=" + posCount +
                ", posType=" + posType +
                ", customerName='" + customerName + '\'' +
                ", customerPhoneNumber='" + customerPhoneNumber + '\'' +
                '}';
    }
}
