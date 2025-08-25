package com.example.api.limepiece.api.category.biz;

import com.example.api.limepiece.rep.jpa.category.CategoryDTO;
import com.example.api.limepiece.rep.jpa.category.CategoryEntityRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryEntityRepository categoryEntityRepository;

    public List<CategoryDTO> selCategoryList() {
        return categoryEntityRepository.findAll().stream()
                .map(s -> new CategoryDTO(s))
                .collect(Collectors.toList());
    }
}
