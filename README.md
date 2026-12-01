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

---

## 담당 역할

**정유림 · 백엔드**

온톨로지 관계 제안을 검토하고 승인해 실제 모델에 적용하는 백엔드 흐름을 구현했습니다. 적용 단계에서 실패해도 승인만 완료된 상태로 남지 않게 트랜잭션 경계를 잡았습니다.

| 구분 | 내용 |
| --- | --- |
| 문제 | 관계 반영 중 오류가 생기면 승인 이력과 실제 데이터의 상태가 달라질 수 있습니다. |
| 처리 | 승인과 실제 적용의 상태를 함께 관리하고, 적용이 실패하면 승인 및 관련 변경을 되돌릴 수 있게 처리합니다. |
| 확인할 코드 | [제안 결정 서비스](backend/src/main/java/com/axcore/platform/review/service/ProposalDecisionService.java) · [제안 적용 서비스](backend/src/main/java/com/axcore/platform/ontology/service/ProposalApplyService.java) |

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
