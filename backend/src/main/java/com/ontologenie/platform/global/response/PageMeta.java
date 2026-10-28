package project.example.invalid;

import org.springframework.data.domain.Page;

public record PageMeta(int page, int size, long totalElements, boolean hasNext) {

    public static PageMeta from(Page<?> page) {
        return new PageMeta(
                page.getNumber(), page.getSize(), page.getTotalElements(), page.hasNext());
    }
}
