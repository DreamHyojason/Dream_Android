# 리팩토링 목표 및 작업 규칙

## 1. 작업 목표

기존 프로젝트의 의존성을 분리하고, 각 레이어의 책임을 명확하게 하기 위해 단계적으로 모듈 분리 및 패키지 구조 개선을 진행한다.

## 2. 작업 순서

### Step 0. Git 추적 대상 정리

- `.gitignore` 파일을 정비한다.
- `.idea/`, `.gradle/`, `**/build/` 등 IDE 및 빌드 과정에서 생성되는 불필요한 파일을 Git 추적 대상에서 제외한다.
- 이미 Git에서 추적 중인 불필요한 파일도 추적을 해제한다.
- 빌드에 필요한 설정 파일 및 소스 코드는 유지한다.

### Step 1. 작업 문서 관리

- 프로젝트 루트에 `goal.md` 파일을 생성한다.
- 리팩토링 과정에서 합의한 결정 사항 및 작업 규칙을 기록한다.
- 새로운 결정 사항은 날짜별로 추가한다.
- 작업 범위 및 구조 변경 시 팀원 간 합의를 거친다.

### Step 2. Presentation Layer 분리

#### 담당자

| 작업 영역 | 담당자 |
|---|---|
| Cafe | 신용우 |
| Fastfood | 황정안 |

#### 이동 대상

- Activity
- Fragment
- ViewModel
- Adapter (Cafe 포함)
- Presentation 전용 Model

#### 패키지 구성

Presentation 모듈 내부에서 기능별로 패키지를 분리한다.

```text
presentation/
└── src/main/java/...
    ├── cafe/
    │   ├── screen/
    │   ├── viewmodel/
    │   ├── adapter/
    │   └── model/
    └── fastfood/
        ├── screen/
        ├── viewmodel/
        ├── adapter/
        └── model/
```

| 패키지 | 역할 |
|---|---|
| `screen` | Activity, Fragment 등 화면 구성 |
| `viewmodel` | 화면 상태 및 사용자 이벤트 관리 |
| `adapter` | RecyclerView 등 화면 관련 Adapter |
| `model` | Presentation Layer 전용 모델 |
| `util` | 화면 관련 유틸리티 (필요시 생성) |
| `mapper` | 레이어 간 모델 변환 (Domain Layer 작업 시 생성) |

## 3. 결정 사항

### 2026.12.19

**Presentation Layer 분리 기준**

- Activity, Fragment, ViewModel을 우선적으로 이동한다.
- Cafe의 Adapter도 Presentation 모듈로 이동한다.
- 화면 관련 모델은 `model` 패키지로 이동한다.
- `util` 패키지는 필요에 따라 생성한다.
- `mapper` 패키지는 Domain Layer 분리 작업 시 생성한다.

**이동 제외 대상**

다음 파일은 이번 Presentation Layer 분리 작업에서 제외한다.

| 기존 경로 | 대상 파일 | 처리 계획 |
|---|---|---|
| `cafe/model/` | `DrinkItemDataList.kt` | Data Layer 분리 시 검토 및 이동 |
| `cafe/util/` | `DrinkDataFactory.kt` | Data Layer 분리 시 검토 및 이동 |

**공통 작업 규칙**

- 현재 단계의 작업 범위를 벗어나는 리팩토링은 지양한다.
- 기존 기능 및 동작을 유지한다.
- 파일 이동 후 패키지 경로와 의존성을 수정한다.
- 작업 완료 후 빌드 및 기존 기능의 정상 동작 여부를 확인한다.
