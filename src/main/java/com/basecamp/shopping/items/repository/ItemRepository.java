package com.basecamp.shopping.items.repository;

import com.basecamp.shopping.items.domain.Items;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ItemRepository extends JpaRepository<Items, Long> {

    Optional<Items> findByIdAndDeletedFalse(Long id);

    List<Items> findAllByDeletedFalse();

    @Modifying
    @Query("""
        update Items i
        set i.stock = i.stock - :quantity
        where i.id = :itemId
          and i.stock >= :quantity
    """)
    int decreaseStock(Long itemId, Integer quantity);
}
