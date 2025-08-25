package com.example.api.limepiece.api.category.act;

import com.example.api.common.base.dto.DataResponseDTO;
import com.example.api.limepiece.api.category.biz.CategoryService;
import com.example.api.limepiece.rep.jpa.category.CategoryDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping(value = {"/api/limepiece/category"})
public class CategoryAction {
    private final CategoryService categoryService;

    @GetMapping("/selCategoryList")
    public DataResponseDTO<List<CategoryDTO>> siteVisitCnt() {
        return DataResponseDTO.of(categoryService.selCategoryList());
    }

}
