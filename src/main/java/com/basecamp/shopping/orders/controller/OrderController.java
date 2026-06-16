package com.basecamp.shopping.orders.controller;

import com.basecamp.shopping.global.base.FailResponse;
import com.basecamp.shopping.global.base.SuccessResponse;
import com.basecamp.shopping.orders.dto.in.OrderCreateRequest;
import com.basecamp.shopping.orders.dto.out.OrderCreateResponse;
import com.basecamp.shopping.orders.dto.out.OrderDetailGetResponse;
import com.basecamp.shopping.orders.dto.out.OrderGetResponse;
import com.basecamp.shopping.orders.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/orders")
@RequiredArgsConstructor
@Tag(name = "주문 관련 API", description = "주문 생성, 조회 API 명세서입니다.")
public class OrderController {

    private final OrderService orderService;

    @Operation(summary = "주문 생성", description = "상품, 수량, 금액으로 주문을 생성합니다.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "주문 생성 성공",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = SuccessResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "요청값 오류",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = FailResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "잘못된 상품 구매 요청",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = FailResponse.class)
                    )
            )
    })
    @PostMapping
    public ResponseEntity<SuccessResponse<OrderCreateResponse>> createItem(@RequestBody @Valid OrderCreateRequest request) {
        OrderCreateResponse orderCreateResponse = orderService.create(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(SuccessResponse
                        .success(orderCreateResponse));
    }

    @Operation(summary = "주문 목록 조회", description = "주문 전체 목록을 조회합니다.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "주문 목록 조회 성공",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = SuccessResponse.class)
                    ))
    })
    @GetMapping
    public ResponseEntity<SuccessResponse<List<OrderGetResponse>>> getOrders() {
        List<OrderGetResponse> orderGetResponseList = orderService.getAll();

        return ResponseEntity
                .ok(SuccessResponse
                        .success(orderGetResponseList));
    }

    @Operation(summary = "주문 단건 조회", description = "단건 주문을 조회합니다.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "주문 단건 조회 성공",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = SuccessResponse.class)
                    )),
            @ApiResponse(
                    responseCode = "404",
                    description = "잘못된 주문 조회 요청",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = FailResponse.class)
                    )
            )
    })
    @GetMapping("/{orderId}")
    public ResponseEntity<SuccessResponse<OrderDetailGetResponse>> getOrder(@PathVariable("orderId") Long orderId) {
        OrderDetailGetResponse orderDetailGetResponse = orderService.get(orderId);

        return ResponseEntity
                .ok(SuccessResponse
                        .success(orderDetailGetResponse));
    }
}
