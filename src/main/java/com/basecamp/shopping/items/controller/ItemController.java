package com.basecamp.shopping.items.controller;

import com.basecamp.shopping.global.base.FailResponse;
import com.basecamp.shopping.items.dto.in.ItemCreateRequest;
import com.basecamp.shopping.items.dto.in.ItemUpdateRequest;
import com.basecamp.shopping.items.dto.out.*;
import com.basecamp.shopping.items.service.ItemService;
import com.basecamp.shopping.global.base.SuccessResponse;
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
@RequestMapping("/v1/items")
@RequiredArgsConstructor
@Tag(name = "상품 관련 API", description = "상품 생성, 조회, 수정, 삭제 API 명세서입니다.")
public class ItemController {

    private final ItemService itemService;

    @Operation(summary = "상품 생성", description = "이름, 설명, 가격, 수량으로 상품을 생성합니다.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "상품 생성 성공",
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
            )
    })
    @PostMapping
    public ResponseEntity<SuccessResponse<ItemCreateResponse>> createItem(@RequestBody @Valid ItemCreateRequest request) {
        ItemCreateResponse itemCreateResponse = itemService.create(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(SuccessResponse
                        .success(itemCreateResponse));
    }

    @Operation(summary = "상품 수정", description = "이름, 설명, 가격, 수량으로 상품을 수정합니다.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "상품 수정 성공",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = SuccessResponse.class)
                    )),
            @ApiResponse(
                    responseCode = "400",
                    description = "요청값 오류",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = FailResponse.class)
                    )),
            @ApiResponse(
                    responseCode = "404",
                    description = "잘못된 상품 수정 요청",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = FailResponse.class)
                    ))
    })
    @PutMapping("/{itemId}")
    public ResponseEntity<SuccessResponse<ItemUpdateResponse>> updateItem(@PathVariable("itemId") Long id, @RequestBody @Valid ItemUpdateRequest request) {
        ItemUpdateResponse itemUpdateResponse = itemService.update(id, request);

        return ResponseEntity
                .ok(SuccessResponse
                        .success(itemUpdateResponse));
    }

    @Operation(summary = "상품 목록 조회", description = "상품을 전체 목록을 조회합니다.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "상품 목록 조회 성공",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = SuccessResponse.class)
                    ))
    })
    @GetMapping
    public ResponseEntity<SuccessResponse<List<ItemGetResponse>>> getItems() {
        List<ItemGetResponse> itemGetResponseList = itemService.getAll();

        return ResponseEntity
                .ok(SuccessResponse
                        .success(itemGetResponseList));
    }

    @Operation(summary = "상품 단일 조회", description = "단일 상품을 조회합니다.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "단일 상품 조회 성공",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = SuccessResponse.class)
                    )),
            @ApiResponse(
                    responseCode = "404",
                    description = "잘못된 상품 조회 요청",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = FailResponse.class)
                    ))
    })
    @GetMapping("/{itemId}")
    public ResponseEntity<SuccessResponse<ItemDetailGetResponse>> getItem(@PathVariable("itemId") Long itemId) {
        ItemDetailGetResponse itemDetailGetResponse = itemService.get(itemId);

        return ResponseEntity
                .ok(SuccessResponse
                        .success(itemDetailGetResponse));
    }

    @Operation(summary = "상품 삭제", description = "상품을 삭제합니다.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "상품 삭제 성공",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = SuccessResponse.class)
                    )),
            @ApiResponse(
                    responseCode = "404",
                    description = "잘못된 상품 삭제 요청",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = FailResponse.class)
                    ))
    })
    @DeleteMapping("/{itemId}")
    public ResponseEntity<SuccessResponse<ItemDeleteResponse>> deleteItem(@PathVariable("itemId") Long itemId) {
        ItemDeleteResponse itemDeleteResponse = itemService.delete(itemId);

        return ResponseEntity
                .ok(SuccessResponse
                        .success(itemDeleteResponse));
    }
}
