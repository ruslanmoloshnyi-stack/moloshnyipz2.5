package com.ua.autoparts.web;
import com.ua.autoparts.domain.Part;
import java.util.List;
public record PageDto<T>(List<T> content, int page, int size, long totalElements, int totalPages) {}
