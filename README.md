<div align="center">

<img src="frontend/public/ontologenie-logo.svg" alt="온톨로지니 로고" width="280" />

# 온톨로지니 — AI 기반 온톨로지 구축 및 업무 데이터 운영 플랫폼

**흩어진 업무 데이터를 객체와 관계로 연결합니다.**<br/>
원천 데이터를 읽어 연결 후보를 제안하고, 담당자가 근거를 검토한 뒤 승인한 관계를 모델에 반영합니다.

![React](https://img.shields.io/badge/React-19-087EA4?logo=react&logoColor=white)
![TypeScript](https://img.shields.io/badge/TypeScript-3178C6?logo=typescript&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4-6DB33F?logo=springboot&logoColor=white)
![FastAPI](https://img.shields.io/badge/FastAPI-009688?logo=fastapi&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?logo=postgresql&logoColor=white)

[개인 포트폴리오](https://jj-yurim.github.io/Portfolio/#projects)

</div>

---

## 왜 만들었나

주문과 자산 정보가 ERP에 있고 작업과 설비 정보가 MES에 있으면, 같은 업무를 따라가려면 두 시스템에서 각각 조회해야 합니다. 이름과 키가 다를 때는 어떤 주문에 어떤 작업이나 설비가 연결되는지 판단하기도 어렵습니다.

온톨로지니는 두 시스템의 데이터를 업무 객체로 나타내고 객체 사이의 연결 규칙을 관리합니다. AI가 연결 후보와 근거를 내면 담당자가 검토·승인합니다. 승인 이후 실제 데이터에 어떻게 반영됐는지는 객체 탐색기와 결정 이력에서 볼 수 있습니다.

| 구분 | 내용 |
| --- | --- |
| 서비스 유형 | 업무 데이터 온톨로지 구축과 운영 |
| 주요 사용자 | 원천 데이터를 연결하는 관리자와 업무 관계를 조회하는 사용자 |
| 주요 흐름 | 소스 등록 → 매핑·분석 → 제안 검토 → 승인 및 적용 → 객체 탐색 |
| 아키텍처 | React SPA · Spring Boot API와 배치 · FastAPI 분석 서비스 · PostgreSQL |
| 변경 데이터 수집 | Kafka와 Debezium 기반 CDC 구성 |

## 담당 역할

**정유림 · 백엔드**

온톨로지 제안의 검토, 결정, 실제 반영을 연결하는 경로를 구현했습니다. 승인 과정에서 모델 적용이 실패하더라도 승인 이력과 데이터의 상태가 어긋나지 않게 트랜잭션 경계를 다뤘습니다.

| 단계 | 확인할 코드 |
| --- | --- |
| 제안 결정 처리 | [ProposalDecisionService](backend/src/main/java/com/axcore/platform/review/service/ProposalDecisionService.java) |
| 제안 유형별 적용 처리 | [ProposalApplyService](backend/src/main/java/com/axcore/platform/ontology/service/ProposalApplyService.java) |
| 승인 트랜잭션 경계 검증 | [ProposalApplyServiceTransactionTests](backend/src/test/java/com/axcore/platform/ontology/service/ProposalApplyServiceTransactionTests.java) |
| 결정 API 통합 테스트 | [ProposalDecisionApiTests](backend/src/test/java/com/axcore/platform/review/controller/ProposalDecisionApiTests.java) |

## 기술 스택

### Frontend

| 영역 | 기술 |
| --- | --- |
| 화면 및 언어 | React 19, TypeScript |
| 빌드와 라우팅 | Vite, React Router |
| 서버 상태 | TanStack Query |
| 객체 관계 시각화 | React Flow |
| 테스트 | Vitest, React Testing Library |

### Backend · AI · 데이터

| 영역 | 기술 |
| --- | --- |
| 플랫폼 API | Java 21, Spring Boot 4, Spring MVC, Spring Security |
| 데이터 저장 및 변경 | PostgreSQL, Spring Data JPA, Flyway |
| 동기화와 예약 실행 | Spring Batch, Kafka, Debezium |
| AI 분석 | Python, FastAPI, OpenAI 호환 LLM API |
| 로컬 개발 | Gradle Wrapper, npm, Docker Compose 설정 |

## A. 문서 범위

이 문서는 소스 연결, 온톨로지 생성과 검토, 객체 탐색, 감사 기록까지 서비스의 동작을 설명합니다. 개인 담당 영역은 위 담당 역할에 표시했습니다. 로컬 실행에는 합성 테스트 데이터와 개발용 환경 변수를 사용합니다.

## B. 목표 서비스 및 구현 범위

```text
데이터 소스 등록 및 연결 검사
    → 원천 테이블·컬럼 확인과 매핑
    → 객체·연결 후보 분석
    → 검토자가 승인·반려·보류 결정
    → 승인 관계 적용
    → 탐색기와 감사 이력에서 확인
```

| 화면·기능 | 저장소에서 확인할 수 있는 범위 |
| --- | --- |
| 데이터 소스 | 연결 정보 관리, 연결 검사, 테이블과 컬럼 조회, 동기화 실행 |
| 온톨로지 정의 | 객체 유형, 속성, 연결 유형과 원천 매핑 |
| 제안 검토 | 분석 제안, 후보 상세, 결정 이력, 승인·반려·보류 |
| 탐색기 | 업무 객체 목록과 상세, 관계 탐색 |
| 체크와 이슈 | 규칙 검사 실행 및 결과 조회, 조치 대상 추적 |
| 업무 액션 | 액션 정의·실행, 권한 설정과 변경 이력 |
| 분석과 에이전트 | 분석 실행과 제안 생성, 업무 질의 대화 |

## C. 데이터베이스 모델링 ERD

핵심 관계를 추린 구조입니다. 각 테이블과 제약 조건은 [Flyway 마이그레이션](backend/src/main/resources/db/migration/)에서 확인할 수 있습니다.

```mermaid
erDiagram
    DATA_SOURCE ||--o{ SOURCE_RESOURCE : contains
    SOURCE_RESOURCE ||--o{ SOURCE_COLUMN : defines
    OBJECT_TYPE ||--o{ PROPERTY_DEFINITION : has
    OBJECT_TYPE ||--o{ OBJECT_INSTANCE : classifies
    LINK_TYPE ||--o{ OBJECT_LINK : describes
    ANALYSIS_RUN ||--o{ PROPOSAL_ITEM : proposes
    PROPOSAL_ITEM ||--o{ PROPOSAL_REVISION : revises
    PROPOSAL_ITEM ||--o{ REVIEW_DECISION : reviews
    ACTION_EXECUTION ||--o{ ENTITY_CHANGE : records
```

### 모델링 특징

- 데이터 연결 정보와 원천 리소스·컬럼을 분리해, 여러 소스에서 읽은 구조를 독립적으로 관리합니다.
- 객체의 정의와 실제 객체 데이터를 별도 모델로 구성합니다. 연결 유형과 연결 인스턴스도 각각 저장합니다.
- 분석 실행, 제안 항목, 개정본, 검토 결정을 분리해 어떤 근거와 개정본에 대해 결정했는지 확인할 수 있습니다.
- 액션 실행과 실제 엔티티 변경을 분리해 하나의 작업에서 어떤 데이터가 바뀌었는지 추적합니다.

## D. 분석 및 제안 반영 흐름

### 1. 원천을 등록하고 후보를 분석

1. 데이터 소스를 등록하면 [소스 API](backend/src/main/java/com/axcore/platform/source/controller/DataSourceController.java)에서 연결을 검사하고 원천 구조를 조회할 수 있습니다.
2. [분석 API](backend/src/main/java/com/axcore/platform/analysis/controller/AnalysisController.java)에 요청을 보내 분석 실행을 생성합니다.
3. [AI 분석 서비스](ai/app/api/analysis_runs.py)가 분석 요청을 받습니다. 제안과 검토 근거가 돌아오면 플랫폼에서 실행 및 제안 목록을 조회합니다.
4. [제안 검토 화면](frontend/src/features/review/ProposalsPage.tsx)에서 후보를 비교하고 승인·반려·보류를 선택합니다.

### 2. 승인 이력과 데이터 반영을 같은 트랜잭션에서 처리

```mermaid
flowchart TD
    A["검토 결정 요청"] --> B["권한·상태 확인 및 대상 잠금"]
    B --> C["결정 이력 기록"]
    C --> D{"승인인가?"}
    D -->|"승인"| E["유형별로 모델에 적용"]
    E --> F["승인 상태와 변경 이력 기록"]
    D -->|"반려·보류"| G["결정 상태와 이력 기록"]
    F --> H["커밋"]
    G --> H
    E -->|"적용 실패"| I["결정 및 데이터 변경 롤백"]
    I --> J["실패 감사 기록을 별도 트랜잭션에서 시도"]
```

검토 중에는 대상의 상태와 결정 조건을 검사합니다. 승인 시 선택한 후보의 반영 데이터를 구성하고, 적용이 성공한 뒤 제안 상태를 변경합니다. 적용 서비스는 호출자가 열어 둔 트랜잭션 안에서 실행됩니다. 중간에 실패하면 결정 이력과 변경을 함께 되돌리고, 실패 감사 기록을 별도 경로로 시도합니다.

| 상황 | 기대 동작 |
| --- | --- |
| 승인 및 적용 성공 | 객체 관계, 승인 상태, 결정 이력이 함께 반영 |
| 반려 또는 보류 | 결정 상태와 이력을 기록 |
| 모델 반영 중 예외 | 해당 결정을 롤백하고 실패 추적 정보 기록 시도 |
| 승인 트랜잭션 없이 적용 호출 | 적용 서비스의 트랜잭션 요구 조건에 의해 거절 |

### 3. 변경 데이터를 다시 조회

등록한 원천의 동기화 이력은 [동기화 화면](frontend/src/features/sources/SourceSyncRuns.tsx)에서 확인합니다. 원천 변경 수집에는 [CDC 구성](infra/cdc/connectors/)이 포함되어 있습니다. 검토자가 승인하여 생긴 변경과 원천에서 수집된 변경은 각각의 이력에서 확인할 수 있습니다.

## E. 핵심 기능

### 1. 데이터 소스와 매핑

관리자는 연결 설정을 등록하고 리소스와 컬럼을 조회합니다. 객체나 속성에 원천을 매핑해, 어느 값에서 업무 객체가 만들어지는지 정의합니다.

### 2. 제안과 검토

분석 결과는 담당자가 검토할 제안으로 정리됩니다. 제안 상세에서 근거와 선택지를 확인하고 결정을 남깁니다. 기존 결정은 [검토 이력 화면](frontend/src/features/review/ProposalHistoryPage.tsx)에서 다시 확인할 수 있습니다.

### 3. 객체·관계 탐색

[객체 탐색기](frontend/src/features/explorer/ExplorerPage.tsx)에서 유형과 속성으로 업무 데이터를 조회하고, 결과의 관계를 탐색합니다. 예를 들어 합성 주문을 조회해 연관된 작업과 설비를 따라갈 수 있습니다.

### 4. 체크, 액션과 감사

[규칙 검사](frontend/src/features/checks/CheckRunsPage.tsx)에서 검증 결과를 살펴봅니다. 업무 액션은 정의된 권한과 실행 조건을 따르고, [감사 화면](frontend/src/features/audit/AuditPage.tsx)에서 실행과 변경 내용을 확인합니다.

## F. 서비스에서 AI를 사용하는 곳

| 활용 | 입력과 처리 | 사람이 확인하는 부분 |
| --- | --- | --- |
| 관계 후보 분석 | 원천 구조와 선택한 범위를 바탕으로 연결 후보를 생성 | 후보의 근거와 실제로 적용할 관계 |
| 업무 질의 | 허용된 범위에서 검색·조회 도구를 사용해 관련 업무 정보를 제시 | 답변이 참조한 객체와 근거 |
| 실행 제안 | 실행 조건이 있는 업무 요청에 대해 검토 가능한 제안을 제공 | 적용 여부와 권한 |

## G. 실행 방법

### 사전 요구 사항

| 항목 | 조건 |
| --- | --- |
| Backend | Java 21, Gradle Wrapper, 로컬 PostgreSQL |
| Frontend | Node.js, npm |
| AI 서비스 | Python 가상 환경, 필요 시 외부 LLM 제공자 설정 |
| 원천 연동 | 테스트용 소스 데이터베이스와 연결 정보 |

### 1. 백엔드

[환경 변수 예시](backend/.env.example)를 기준으로 실행 프로세스에 `SPRING_PROFILES_ACTIVE=api,local`, `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`와 개발용 초기 관리자 설정을 지정합니다. Flyway가 로컬 스키마를 준비합니다.

```powershell
cd backend
.\gradlew.bat bootRun
```

macOS 또는 Linux에서는 `./gradlew bootRun`을 사용합니다. 테스트에서 실제 PostgreSQL을 사용하는 항목은 해당 DB 환경을 준비해야 합니다.

### 2. AI 서비스

별도 터미널에서 Python 가상 환경을 활성화합니다. [AI 환경 변수 예시](ai/.env.example)를 복사해 모델 주소, 키와 로컬 백엔드 연동 값을 설정합니다.

```bash
cd ai
python -m pip install -r requirements.txt
python -m uvicorn main:app --port 8000
```

AI 서비스 상태는 `http://localhost:8000/health`로 확인합니다.

### 3. 프런트엔드

[프런트엔드 환경 변수 예시](frontend/.env.example)의 `API_PROXY_TARGET`을 로컬 백엔드에 맞춥니다.

```bash
cd frontend
npm ci
npm run dev
```

### 주요 API 엔드포인트

| 요청 | 동작 |
| --- | --- |
| `GET /api/v1/sources` | 원천 데이터 소스 목록 |
| `POST /api/v1/sources/{id}/test-connection` | 연결 확인 요청 |
| `POST /api/v1/analyses` | 분석 시작 |
| `GET /api/v1/analyses/{id}/proposals` | 분석 결과의 제안 목록 |
| `GET /api/v1/proposals/{id}` | 제안 상세 |
| `POST /api/v1/proposals/{id}/decisions` | 제안 결정 |
| `GET /api/v1/proposals/{id}/decisions` | 결정 이력 |
| `GET /api/v1/checks/runs` | 규칙 검사 실행 목록 |

## H. 기타 기록

### 저장소 구조

```text
frontend/  데이터 소스·검토·탐색기 화면
backend/   플랫폼 API, 배치, 승인 및 적용, Flyway
ai/        FastAPI 분석 서비스와 테스트
infra/     로컬 인프라 및 변경 데이터 수집 구성
```

### 테스트와 확인 범위

| 확인 대상 | 방법 |
| --- | --- |
| 프런트엔드 빌드 | `frontend/`에서 `npm run build` |
| 승인 적용 트랜잭션 | `backend/`에서 `./gradlew test --tests '*ProposalApplyServiceTransactionTests'` |
| 검토 API | [제안 결정 API 테스트](backend/src/test/java/com/axcore/platform/review/controller/ProposalDecisionApiTests.java)에 있는 권한·결정 사례 확인 |
| 서비스 연동 | 합성 소스로 분석 → 검토 → 승인 → 객체 조회 → 이력 확인 |

### 트러블슈팅과 설계에서 확인한 점

| 상황 | 처리 |
| --- | --- |
| 승인 기록은 남았는데 모델에 적용되지 않음 | 결정 기록과 실제 반영을 같은 트랜잭션에서 처리 |
| 반영 실패의 단서를 추적하기 어려움 | 실패 감사 기록을 별도 트랜잭션에서 시도 |
| 원천 정보와 객체 속성의 대응이 불명확함 | 원천 리소스·컬럼·매핑을 분리해 조회 가능하게 구성 |
| 분석 실행과 검토가 서로 다른 시점에 발생함 | 분석 실행, 제안, 개정, 검토 결정을 별도 ID로 관리 |

### 재현 범위

공개본은 업무 데이터와 조직 내부 운영 자료를 제외한 코드입니다. 합성 소스를 연결해 주요 흐름을 재현할 수 있으며, 분석과 원천 동기화에는 로컬 설정 및 서비스 준비가 필요합니다.
