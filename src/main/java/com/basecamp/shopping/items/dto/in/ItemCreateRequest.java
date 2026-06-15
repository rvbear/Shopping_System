package com.basecamp.shopping.items.dto.in;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ItemCreateRequest(
        @NotBlank(message = "상품 이름은 필수 사항입니다.")
        String name,

        @NotBlank(message = "상품 설명은 필수 사항입니다.")
        String description,

        @NotNull(message = "상품 가격은 필수 사항입니다.")
        @Min(value = 0, message = "상품 가격은 0 이상이어야 합니다.")
        Integer price,

        @NotNull(message = "수량은 필수 사항입니다.")
        @Min(value = 1, message = "수량은 1 이상이어야 합니다.")
        Integer stock
) {
}
