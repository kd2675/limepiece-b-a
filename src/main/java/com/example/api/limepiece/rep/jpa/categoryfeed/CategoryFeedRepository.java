package com.example.api.limepiece.rep.jpa.categoryfeed;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryFeedRepository extends JpaRepository<CategoryFeedEntity, Long> {
}
