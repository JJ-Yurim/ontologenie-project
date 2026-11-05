package project.example.invalid;

import project.example.invalid;
import project.example.invalid;
import project.example.invalid;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ActionDefinitionRepository extends JpaRepository<ActionDefinition, Long> {

    Optional<ActionDefinition> findByCode(String code);

    boolean existsByCode(String code);

    /** 사용 중인 정의를 실행 방식별로 코드 순으로 읽는다. Agent용 실행 가능 Action 목록이 쓴다. */
    List<ActionDefinition> findByActionModeAndIsActiveTrueOrderByCodeAsc(ActionMode actionMode);

    /** API 087. 조건이 null이면 거르지 않는다. 코드 순. */
    @Query(
            """
            select d from ActionDefinition d
            where (:active is null or d.isActive = :active)
              and (:actionKind is null or d.actionKind = :actionKind)
            order by d.code, d.id
            """)
    Page<ActionDefinition> search(
            @Param("active") Boolean active,
            @Param("actionKind") ActionKind actionKind,
            Pageable pageable);
}
