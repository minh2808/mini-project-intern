package com.mini.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class PageResponseDto<T> {
    private int total;
    private List<T> items ;
}
