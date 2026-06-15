package com.basecamp.shopping.items.controller;

import com.basecamp.shopping.items.dto.in.ItemCreateRequest;
import com.basecamp.shopping.items.dto.out.ItemCreateResponse;
import com.basecamp.shopping.items.service.ItemService;
import com.basecamp.shopping.global.base.SuccessResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @Operation(summary = "상품 생성", description = "이름, 설명, 수량으로 상품을 생성합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "상품 생성 성공"),
            @ApiResponse(responseCode = "400", description = "요청값 오류")
    })
    @PostMapping
    public ResponseEntity<SuccessResponse<ItemCreateResponse>> createItem(@RequestBody @Valid ItemCreateRequest request) {
        ItemCreateResponse itemCreateResponse = itemService.create(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(SuccessResponse
                        .success(itemCreateResponse));
    }
}
