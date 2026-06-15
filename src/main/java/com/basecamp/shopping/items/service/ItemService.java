package com.basecamp.shopping.items.service;

import com.basecamp.shopping.items.domain.Items;
import com.basecamp.shopping.items.dto.in.ItemCreateRequest;
import com.basecamp.shopping.items.dto.out.ItemCreateResponse;
import com.basecamp.shopping.items.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
}
