package com.basecamp.shopping.items.service;

import com.basecamp.shopping.global.exception.ErrorCode;
import com.basecamp.shopping.items.domain.Items;
import com.basecamp.shopping.items.repository.ItemRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemQueryService {

    private final ItemRepository itemRepository;

    public Items getItem(Long itemId) {
        return itemRepository.findByIdAndDeletedFalse(itemId)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                ErrorCode.ITEM_NOT_FOUND.getCode()
                        ));
    }

    public List<Items> getItemAll() {
        return itemRepository.findAllByDeletedFalse();
    }

    public void save(Items items) {
        itemRepository.save(items);
    }

    public void sell(Long itemId, Integer quantity) {
        int updatedCount = itemRepository.decreaseStock(itemId, quantity);

        if (updatedCount == 0) {
            throw new IllegalStateException("상품의 재고가 부족합니다.");
        }
    }
}
