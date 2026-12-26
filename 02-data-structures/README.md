# 02. Data Structures

자료구조의 동작 원리와 직접 구현한 코드를 정리합니다.

## 학습 범위
- 배열과 동적 배열
- 연결 리스트
- 스택과 큐
- 해시 테이블
- 트리와 힙
- 그래프 표현

## 구현 기준
- 주요 연산의 시간 복잡도 명시
- 빈 자료구조, 단일 원소, 중복 원소, 용량 경계 테스트
- 가능하면 Java 표준 라이브러리 구현과 직접 구현을 비교

## 큐: 원형 배열 구현

[queues/CircularQueueDemo.java](queues/CircularQueueDemo.java)는 고정 크기 배열로 FIFO 큐를 구현한 실행 가능한 예제입니다.

- `front`: 다음에 제거할 원소의 인덱스
- `size`: 현재 저장된 원소 수
- 삽입 위치(`rear`): `(front + size) % capacity`
- 마지막 인덱스 다음에 처음으로 돌아가는 모듈러 연산으로 배열 공간을 재사용합니다.
- `front`와 `size`를 함께 사용하므로 배열 한 칸을 비워둘 필요 없이 모든 용량을 사용할 수 있습니다.

| 연산 | 시간 복잡도 |
|---|---:|
| enqueue | O(1) |
| dequeue | O(1) |
| peek | O(1) |
| size / isEmpty / isFull | O(1) |

큐가 가득 찼을 때 삽입하면 `IllegalStateException`, 비어 있을 때 조회·삭제하면 `NoSuchElementException`을 던집니다. null 원소는 허용하지 않습니다.

### 실행 및 자체 테스트

JDK 17 이상에서 다음 명령을 실행합니다.

```bash
javac CircularQueueDemo.java
java CircularQueueDemo
```

정상 실행 시 `All CircularQueueDemo checks passed.`가 출력됩니다. 테스트는 빈 큐, FIFO 순서, 원형 인덱스 래핑, 가득 찬 큐, null 입력, 잘못된 용량을 확인합니다.

## 기존 코드
기존 Stack, LRU Cache 등 관련 코드는 실행 및 설명을 보강한 뒤 이 영역으로 편입할 예정입니다.
