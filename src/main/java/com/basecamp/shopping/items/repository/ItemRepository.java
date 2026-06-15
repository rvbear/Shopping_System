package com.basecamp.shopping.items.repository;

import com.basecamp.shopping.items.domain.Items;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ItemRepository extends JpaRepository<Items, Long> {

    Optional<Items> findByIdAndDeletedFalse(Long id);

    List<Items> findAllByDeletedFalse();
}
