package com.basecamp.shopping.items.service;

import com.basecamp.shopping.items.domain.Items;
import com.basecamp.shopping.items.dto.in.ItemCreateRequest;
import com.basecamp.shopping.items.dto.in.ItemUpdateRequest;
import com.basecamp.shopping.items.dto.out.ItemCreateResponse;
import com.basecamp.shopping.items.dto.out.ItemDetailGetResponse;
import com.basecamp.shopping.items.dto.out.ItemGetResponse;
import com.basecamp.shopping.items.dto.out.ItemUpdateResponse;
import com.basecamp.shopping.items.repository.ItemRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemService {

    private final ItemRepository itemRepository;

    @Transactional
    public ItemCreateResponse create(ItemCreateRequest request) {
        Items item = Items.from(
                request.name(),
                request.description(),
                request.price(),
                request.stock());

        itemRepository.save(item);

        return ItemCreateResponse.from(item);
    }

    @Transactional
    public ItemUpdateResponse update(Long itemId, ItemUpdateRequest request) {
        Items item = itemRepository.findById(itemId).orElseThrow(
                () -> new EntityNotFoundException("Item not found with id: " + itemId)
        );

        item.update(request.name(), request.description(), request.price(), request.stock());

        Items updateItem = itemRepository.save(item);

        return ItemUpdateResponse.from(updateItem);
    }

    @Transactional(readOnly = true)
    public List<ItemGetResponse> getAll() {
        return itemRepository.findAll().stream()
                .map(ItemGetResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public ItemDetailGetResponse get(Long itemId) {
        Items item = itemRepository.findById(itemId).orElseThrow(
                () -> new EntityNotFoundException("Item not found with id: " + itemId)
        );

        return ItemDetailGetResponse.from(item);
    }
}
