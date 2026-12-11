package com.example.order.dto.request;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
public class OrderRequestDto {

    private Long itemId;
    private Integer quantity;

}