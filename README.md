<div align="center">

<img src="frontend/public/ontologenie-logo.svg" alt="온톨로지니 로고" width="280" />

# 온톨로지니 — AI 제안으로 업무 데이터의 관계를 연결하는 플랫폼

<strong>흩어진 업무 데이터를 관계로 탐색한다</strong><br/>AI가 제안한 관계를 사람이 검토하고 승인해 반영하는 온톨로지 플랫폼

![React](https://img.shields.io/static/v1?label=React&message=19&color=087EA4&style=flat-square&logo=react&logoColor=white)
![TypeScript](https://img.shields.io/static/v1?label=TypeScript&message=Frontend&color=3178C6&style=flat-square&logo=typescript&logoColor=white)
![Spring Boot](https://img.shields.io/static/v1?label=Spring%20Boot&message=4&color=6DB33F&style=flat-square&logo=springboot&logoColor=white)
![FastAPI](https://img.shields.io/static/v1?label=FastAPI&message=AI&color=009688&style=flat-square&logo=fastapi&logoColor=white)
![PostgreSQL](https://img.shields.io/static/v1?label=PostgreSQL&message=DB&color=4169E1&style=flat-square&logo=postgresql&logoColor=white)

[개인 포트폴리오에서 프로젝트 보기](https://jj-yurim.github.io/Portfolio/#projects)

</div>

---

## 왜 만들었나

ERP와 MES에 같은 업무의 정보가 흩어져 있으면 자산, 주문, 공정의 연결 관계를 파악하기 어렵습니다. 온톨로지니는 업무 데이터를 객체와 관계로 표현합니다. AI가 연결 후보를 제안하면 담당자가 근거를 검토하고 실제 모델에 반영할 내용을 결정합니다.

| 구분 | 내용 |
| --- | --- |
| 서비스 유형 | 업무 데이터 온톨로지 및 AI 제안 검토 플랫폼 |
| 사용자 흐름 | 데이터 소스 연결 → 관계 후보 분석 → 제안 검토 → 승인 및 반영 → 탐색 |
| 구성 | React UI · Spring Boot API · FastAPI AI 분석 · PostgreSQL |

---

## 기술 스택

| 영역 | 기술 |
| --- | --- |
| Frontend | React 19, TypeScript, Vite, TanStack Query, React Flow |
| Backend | Java 21, Spring Boot 4, Spring Security, Flyway |
| AI 분석 | Python, FastAPI, OpenAI 호환 LLM 연동 |
| 데이터 및 동기화 | PostgreSQL, Kafka·Debezium 기반 변경 데이터 수집 |

---

## 핵심 기능

- **데이터 소스 및 온톨로지 정의** · 연결할 원천과 업무 객체·관계를 정의하고 관리합니다.
- **AI 제안 검토** · AI가 만든 관계 후보와 근거를 확인하고 승인 또는 반려합니다.
- **객체 탐색** · 승인해 반영한 업무 객체와 관계를 목록과 그래프로 탐색합니다.
- **변경 기록** · 제안 결정 및 적용 결과를 이력으로 확인합니다.

### 이용 흐름

1. [데이터 소스](frontend/src/features/sources/SourcesPage.tsx)에서 연동할 시스템과 연결 설정을 관리합니다.
2. 분석을 요청하면 AI 서비스가 데이터 관계 후보를 제안합니다. [제안 검토](frontend/src/features/review/ProposalsPage.tsx)에서 항목과 근거를 보고 승인·반려·보류를 선택합니다.
3. 승인한 항목은 온톨로지에 적용합니다. [객체 탐색기](frontend/src/features/explorer/ExplorerPage.tsx)에서 업무 객체와 관계를 확인하고 [제안 이력](frontend/src/features/review/ProposalHistoryPage.tsx)에서 결정 기록을 봅니다.

| 단계 | 확인할 코드 |
| --- | --- |
| 분석 요청 | [분석 API](backend/src/main/java/com/axcore/platform/analysis/controller/AnalysisController.java) · [AI 분석 요청 수신](ai/app/api/analysis_runs.py) |
| 제안 검토와 결정 | [제안 API](backend/src/main/java/com/axcore/platform/review/controller/ProposalController.java) · [결정 입력 화면](frontend/src/features/review/ProposalDecision.tsx) |
| 관계 반영 | [제안 적용 서비스](backend/src/main/java/com/axcore/platform/ontology/service/ProposalApplyService.java) |
| 업무 객체와 관계 탐색 | [탐색 화면](frontend/src/features/explorer/ExplorerPage.tsx) |

### 주요 API

| 요청 | 동작 |
| --- | --- |
| `POST /api/v1/analyses` | 데이터 관계 분석 시작 |
| `GET /api/v1/analyses/{id}/proposals` | 분석에서 만들어진 제안 목록 조회 |
| `GET /api/v1/proposals/{id}` | 검토 항목 상세 조회 |
| `POST /api/v1/proposals/{id}/decisions` | 승인·반려·보류 결정 |
| `GET /api/v1/proposals/{id}/decisions` | 제안 결정 이력 조회 |

---

## 담당 역할

**정유림 · 백엔드**

온톨로지 관계 제안을 검토하고 승인해 실제 모델에 적용하는 백엔드 흐름을 구현했습니다. 적용 단계에서 실패해도 승인만 완료된 상태로 남지 않게 트랜잭션 경계를 잡았습니다.

| 구분 | 내용 |
| --- | --- |
| 문제 | 관계 반영 중 오류가 생기면 승인 이력과 실제 데이터의 상태가 달라질 수 있습니다. |
| 처리 | 승인과 실제 적용의 상태를 함께 관리하고, 적용이 실패하면 승인 및 관련 변경을 되돌릴 수 있게 처리합니다. |
| 확인할 코드 | [제안 결정 서비스](backend/src/main/java/com/axcore/platform/review/service/ProposalDecisionService.java) · [제안 적용 서비스](backend/src/main/java/com/axcore/platform/ontology/service/ProposalApplyService.java) |

### 대표 구현 · 제안 결정과 반영을 같은 트랜잭션에서 처리

1. [제안 결정 서비스](backend/src/main/java/com/axcore/platform/review/service/ProposalDecisionService.java)가 권한과 결정 조건을 검사하고, 제안을 잠근 뒤 결정 이력을 기록합니다.
2. 승인 시 요청에서 선택한 옵션의 반영 데이터를 해석해 [적용 서비스](backend/src/main/java/com/axcore/platform/ontology/service/ProposalApplyService.java)로 전달합니다. 적용 서비스는 호출자가 연 트랜잭션에서 실행하고, 제안 종류에 맞는 처리기를 선택합니다. 적용 결과를 받은 뒤 제안 상태를 승인으로 변경합니다.
3. 적용에 실패하면 결정 이력과 데이터 변경을 함께 롤백합니다. 실패 감사 기록은 별도 트랜잭션에 남길 수 있어 반영에 실패한 요청을 추적할 수 있습니다.
4. [트랜잭션 테스트](backend/src/test/java/com/axcore/platform/ontology/service/ProposalApplyServiceTransactionTests.java)에서 호출자 트랜잭션 없이 적용을 실행할 수 없는 경우와 적용 실패로 롤백되는 경계를 확인합니다.

| 결정 | 시스템 동작 |
| --- | --- |
| 승인 | 실제 모델에 반영한 뒤 승인 상태와 변경 이력 저장 |
| 반려 또는 보류 | 결정 상태와 이력을 저장 |
| 적용 실패 | 결정 및 실제 데이터 변경을 롤백하고 실패 감사 기록을 별도로 시도 |

---

## 시스템 흐름

```mermaid
flowchart LR
  A["업무 데이터 소스"] --> B["AI 관계 후보 분석"]
  B --> C["검토 화면"]
  C --> D{"담당자 결정"}
  D -->|"승인"| E["온톨로지에 반영"]
  D -->|"반려"| F["결정 이력"]
  E --> G["객체·관계 탐색"]
```

### 폴더 구조

```
frontend/   데이터 소스·제안 검토·객체 탐색 화면
backend/    플랫폼 API·승인 및 반영·DB 마이그레이션
ai/         온톨로지 분석과 제안 생성
infra/      인프라 및 CDC 구성
```

---

## 실행 방법

Java 21, Python 가상 환경, Node.js 및 PostgreSQL을 준비합니다.

**백엔드** [환경 변수 예시](backend/.env.example)를 참고해 `SPRING_PROFILES_ACTIVE=api,local`과 로컬 DB 접속 정보를 프로세스 환경 변수로 설정합니다. `backend/`에서 `./gradlew bootRun`을 실행합니다. Windows에서는 `.\gradlew.bat bootRun`을 사용합니다.

**AI 서비스** `ai/`에서 Python 가상 환경을 사용합니다. [환경 변수 예시](ai/.env.example)를 바탕으로 로컬 `.env`에 LLM 제공자 주소와 API 키를 넣습니다.

```bash
cd ai
python -m pip install -r requirements.txt
python -m uvicorn main:app --port 8000
```

**프런트엔드** [환경 변수 예시](frontend/.env.example)에서 `API_PROXY_TARGET`이 로컬 백엔드를 가리키도록 설정합니다.

```bash
cd frontend
npm ci
npm run dev
```

실제 ERP·MES 연동 대신 합성 데이터로 확인할 수 있습니다. AI 제안부터 데이터 반영까지 확인하려면 사용하는 로컬 데이터 소스와 AI 서비스 접속 정보를 준비합니다.

### 로컬에서 확인할 순서

- 로컬 PostgreSQL과 초기 관리자 계정을 설정합니다. 서버 시작 후 마이그레이션이 적용되면 로그인 화면에서 데이터 소스와 검토 화면을 열어 봅니다.
- 실제 연동 대신 합성 소스를 등록합니다. AI 서비스까지 연결한 환경에서는 분석 요청, 제안 검토, 승인 후 객체 탐색, 결정 이력 순으로 확인합니다.
- 권한과 트랜잭션 동작은 위 테스트 파일과 [결정 API 통합 테스트](backend/src/test/java/com/axcore/platform/review/controller/ProposalDecisionApiTests.java)에서 확인할 수 있습니다.
