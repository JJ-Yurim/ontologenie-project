package project.example.invalid;

import project.example.invalid;
import project.example.invalid;
import project.example.invalid;
import project.example.invalid;
import project.example.invalid;
import project.example.invalid;
import project.example.invalid;
import project.example.invalid;
import project.example.invalid;
import project.example.invalid;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.data.domain.Page;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/** API 076 객체 검색, 077 상세, 078 활성 관계 조회. */
@RestController
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
@RequiredArgsConstructor
public class ObjectSearchController {

    private final ObjectSearchQuery objects;
    private final ObjectDetailQuery details;

    @GetMapping("/api/v1/objects")
    public ApiResponse<List<ObjectSearchResponse>> search(
            @Valid @ModelAttribute ObjectSearchRequest request,
            @AuthenticationPrincipal LoginAccount actor) {
        return paged(objects.search(actor, request));
    }

    @GetMapping("/api/v1/objects/{id}")
    public ApiResponse<ObjectDetailResponse> detail(
            @PathVariable @Positive long id, @AuthenticationPrincipal LoginAccount actor) {
        return new ApiResponse<>(details.detail(actor, id), null);
    }

    @GetMapping("/api/v1/objects/{id}/links")
    public ApiResponse<List<ObjectLinkResponse>> links(
            @PathVariable @Positive long id,
            @Valid @ModelAttribute ObjectLinkSearchRequest request,
            @AuthenticationPrincipal LoginAccount actor) {
        return paged(details.links(actor, id, request));
    }

    private static <T> ApiResponse<List<T>> paged(Page<T> page) {
        // Page.hasNext()는 page가 Integer.MAX_VALUE이면 다음 페이지 번호를 계산할 때 int 범위를 넘는다.
        boolean hasNext = page.getPageable().getOffset() + page.getSize() < page.getTotalElements();
        return new ApiResponse<>(
                page.getContent(),
                new PageMeta(page.getNumber(), page.getSize(), page.getTotalElements(), hasNext));
    }
}
