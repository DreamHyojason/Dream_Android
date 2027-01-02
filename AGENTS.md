# 효자손 개발 시작

1. 효자손 코드 작업을 시작할 때 **HyojaRAG Engine의 `get_work_context`**를 호출한다. 작업 내용은 `task`, 관련 분류는 `categories`, 변경할 Gradle 모듈은 `modules`로 전달한다. 예를 들어 카페 화면 표시 변경은 `categories: ["개발"]`, `modules: ["presentation"]`을 사용한다. 분류가 불분명하면 `get_required_context`에서 분류 목록을 확인한다.
2. 코드 수정 전에 `required_context.status`와 `status`가 모두 `ready`인지 확인한다. `blocked`가 참이거나 MCP에 연결할 수 없으면 변경을 멈추고 원인과 누락 경로를 알린다. 작업 범위나 변경 모듈이 늘어나면 추가 범위를 넣어 다시 조회한다. 필요한 근거가 빠져 있으면 엔진에서 해당 문서 원문을 확인한다.
3. 프로젝트 문서는 HyojaRAG Engine으로 조회한다. 문서도 변경할 때는 `문서관리` 범위를 추가하고, 문서 변경 요청은 문방사우에서 검수 대기까지 진행한다.
