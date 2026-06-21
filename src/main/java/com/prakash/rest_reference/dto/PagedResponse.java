package com.prakash.rest_reference.dto;

import org.springframework.data.domain.Page;

import java.util.List;
import java.util.function.Function;

public record PagedResponse<T>(List<T> data, PageMeta meta) {

    public record PageMeta(
            int page,
            int size,
            long totalElements,
            int totalPages,
            boolean hasNext,
            boolean hasPrevious
    ) {
    }

    public static <E, T> PagedResponse<T> from(Page<E> page, Function<E, T> mapper) {
        List<T> data = page.getContent().stream().map(mapper).toList();
        PageMeta meta = new PageMeta(
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.hasNext(),
                page.hasPrevious()
        );
        return new PagedResponse<>(data, meta);
    }
}