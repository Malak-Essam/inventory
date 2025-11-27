package com.malak.inventory.dtos;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiPageResponse<T> {
    private boolean success;
    private String message;
    private List<T> data;
    private Integer pageNumber;
    private Integer pageSize;
    private Long totalElements;
    private Integer totalPages;
    private Boolean isFirst;
    private Boolean isLast;
    private LocalDateTime timestamp;

    // Success response - takes Page directly
    public static <T> ApiPageResponse<T> success(Page<T> page, String message) {
        return ApiPageResponse.<T>builder()
                .success(true)
                .message(message)
                .data(page.getContent())  // Extract data from page
                .pageNumber(page.getNumber())
                .pageSize(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .isFirst(page.isFirst())
                .isLast(page.isLast())
                .timestamp(LocalDateTime.now())
                .build();
    }

    // Success response with default message
    public static <T> ApiPageResponse<T> success(Page<T> page) {
        return success(page, "Operation successful");
    }
}