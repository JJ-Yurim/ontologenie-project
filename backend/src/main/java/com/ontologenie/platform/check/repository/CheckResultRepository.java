package project.example.invalid;

import project.example.invalid;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface CheckResultRepository
        extends JpaRepository<CheckResult, Long>, JpaSpecificationExecutor<CheckResult> {}
