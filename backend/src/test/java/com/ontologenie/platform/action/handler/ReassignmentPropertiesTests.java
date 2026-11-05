package project.example.invalid;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.boot.validation.autoconfigure.ValidationAutoConfiguration;
import org.springframework.context.annotation.Configuration;

/** 재배정 설정이 빠지면 실행 중 실패하지 않도록 서버 시작 단계에서 막는다. */
class ReassignmentPropertiesTests {

    private final ApplicationContextRunner runner =
            new ApplicationContextRunner()
                    .withConfiguration(AutoConfigurations.of(ValidationAutoConfiguration.class))
                    .withUserConfiguration(Config.class);

    @Test
    void failsToStartWhenSettingIsMissing() {
        runner.withPropertyValues(
                        "ontologenie.reassignment.equipment.type=Equipment",
                        "ontologenie.reassignment.equipment.code=code",
                        "ontologenie.reassignment.equipment.kind=kind")
                .run(context -> assertThat(context).hasFailed());
    }

    @Test
    void startsWithCompleteSettings() {
        runner.withPropertyValues(
                        "ontologenie.reassignment.equipment.type=Equipment",
                        "ontologenie.reassignment.equipment.code=code",
                        "ontologenie.reassignment.equipment.kind=kind",
                        "ontologenie.reassignment.equipment.capacity=capacity_ton",
                        "ontologenie.reassignment.work-order.type=WorkOrder",
                        "ontologenie.reassignment.work-order.number=wo_no",
                        "ontologenie.reassignment.work-order.product=product_code",
                        "ontologenie.reassignment.work-order.status=status",
                        "ontologenie.reassignment.work-order.movable-statuses=대기,진행",
                        "ontologenie.reassignment.operation.type=WorkOrderOperation",
                        "ontologenie.reassignment.operation.work-order=wo_no",
                        "ontologenie.reassignment.operation.sequence=op_seq",
                        "ontologenie.reassignment.operation.equipment=equipment_code",
                        "ontologenie.reassignment.operation.status=status",
                        "ontologenie.reassignment.operation.finished-statuses=완료",
                        "ontologenie.reassignment.routing.type=Routing",
                        "ontologenie.reassignment.routing.product=product_code",
                        "ontologenie.reassignment.routing.sequence=op_seq",
                        "ontologenie.reassignment.routing.equipment-kind=equipment_kind",
                        "ontologenie.reassignment.routing.min-capacity=min_tonnage")
                .run(context -> assertThat(context).hasNotFailed());
    }

    @Configuration(proxyBeanMethods = false)
    @EnableConfigurationProperties(ReassignmentProperties.class)
    static class Config {}
}
