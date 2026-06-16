package com.basecamp.shopping.items.service;

import com.basecamp.shopping.items.domain.Items;
import com.basecamp.shopping.items.dto.in.ItemCreateRequest;
import com.basecamp.shopping.items.dto.in.ItemUpdateRequest;
import com.basecamp.shopping.items.dto.out.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemService {

    private final ItemQueryService itemQueryService;

    @Transactional
    public ItemCreateResponse create(ItemCreateRequest request) {
        Items item = Items.from(
                request.name(),
                request.description(),
                request.price(),
                request.stock());

        itemQueryService.save(item);

        return ItemCreateResponse.from(item);
    }

    @Transactional
    public ItemUpdateResponse update(Long itemId, ItemUpdateRequest request) {
        Items item = itemQueryService.getItem(itemId);

        item.update(request.name(), request.description(), request.price(), request.stock());

        return ItemUpdateResponse.from(item);
    }

    @Transactional(readOnly = true)
    public List<ItemGetResponse> getAll() {
        return itemQueryService.getItemAll().stream()
                .map(ItemGetResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public ItemDetailGetResponse get(Long itemId) {
        Items item = itemQueryService.getItem(itemId);

        return ItemDetailGetResponse.from(item);
    }

    @Transactional
    public ItemDeleteResponse delete(Long itemId) {
        Items item = itemQueryService.getItem(itemId);

        item.delete();

        return ItemDeleteResponse.from(item);
    }
}
