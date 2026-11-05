package project.example.invalid;

import project.example.invalid;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActionExecutionRepository extends JpaRepository<ActionExecution, Long> {

    /** 091 중복 실행 방지. request_id는 UNIQUE다. */
    Optional<ActionExecution> findByRequestId(UUID requestId);
}
