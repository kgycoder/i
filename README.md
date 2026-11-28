# SYNC

Apple Music 스타일의 안드로이드 음악 스트리밍 앱. 현재 **1단계(골격)** 까지 구현되어 있다.

## 1단계 범위

- 프로젝트 설정: Gradle 9.5.0 / AGP 9.3.3 / Kotlin 2.4.21, 버전 카탈로그, Hilt, GitHub Actions
- 테마: 다크/라이트, 포인트 컬러, 타이포그래피, 치수 토큰 (`ui/theme`)
- 내비게이션: 홈 · 새로운 음악 · 라디오 · 보관함 · 검색 · 설정 (`ui/navigation`)
  - 탭 전환은 크로스페이드, 설정은 오른쪽에서 슬라이드
- 하단 UI: 내비게이션 캡슐(4탭) + 검색 버튼 + 정적 미니 플레이어
- NP UI: 미니 플레이어 탭으로 진입하는 전체 화면 틀 (아래로 슬라이드, 뒤로가기/닫기)
- 홈 상단 빠른 검색, 모든 메인 화면 오른쪽 상단 햄버거 → 설정
- MVVM + 단방향 데이터 흐름의 틀 (`PlayerViewModel`: State 아래로, Event 위로)
- 아이콘: 직접 그린 벡터 (`SyncIcons`), Apple 에셋 미사용

플레이어 상태는 샘플 값이며, 앨범/곡 목록은 자리표시자다. 실제 데이터는 이후 단계에서 연결한다.

## minSdk / targetSdk 결정

| 항목 | 값 | 근거 |
| --- | --- | --- |
| minSdk | 26 | `backdrop`(AndroidLiquidGlass) 라이브러리 자체는 minSdk 21, 카탈로그 앱은 23. Compose/Media3가 요구하는 하한(23)을 넘기되, 어댑티브 아이콘·알림 채널 등을 호환 코드 없이 쓰기 위해 26으로 정했다. |
| compileSdk | 37.1 | Compose 1.13.0이 API 37.1 이상으로 컴파일할 것을 요구한다. AGP 9 DSL의 `release(37) { minorApiLevel = 1 }`로 지정한다. (정수 37은 37.0이라 빌드가 실패함) |
| targetSdk | 36 | 37 동작 변경 대응은 별도 검증이 필요해 한 단계 낮게 둔다. 나중에 올려도 된다. |

**Liquid Glass의 OS별 동작 (5단계에서 구현):** 굴절 효과는 AGSL `RuntimeShader`가 필요해 API 33+에서만 가능하다.
API 31~32는 블러까지, 그 아래는 현재의 반투명 표면(`GlassSurface`)으로 대체한다.

## 의존성 버전 (2026-11-27 직접 확인)

| 라이브러리 | 버전 | 확인 출처 |
| --- | --- | --- |
| AGP | 9.3.3 | developer.android.com AGP 9.3 릴리스 노트 |
| Gradle | 9.5.0 | AGP 9.3 최소/기본 버전. 최신은 9.9.2지만 AGP가 검증한 버전을 사용 |
| Kotlin | 2.4.21 | github.com/JetBrains/kotlin 최신 릴리스. backdrop 2.0.0이 Kotlin 2.4로 빌드됨 |
| KSP | 2.3.14 | github.com/google/ksp 최신 릴리스 |
| Hilt (Dagger) | 2.60.1 | github.com/google/dagger 최신 릴리스 |
| androidx.hilt | 1.4.0 | AndroidX 릴리스 노트 (`hiltViewModel`은 `hilt-lifecycle-viewmodel-compose`로 이동) |
| Compose | 1.13.0 / Material3 1.5.0 | AndroidX 버전 표 |
| Navigation Compose | 2.10.2 | AndroidX 버전 표 |
| Lifecycle / Activity / Core | 2.11.1 / 1.13.0 / 1.19.1 | AndroidX 버전 표 |
| Coroutines | 1.11.0 | github.com/Kotlin/kotlinx.coroutines 최신 릴리스 |
| Media3 | 1.11.1 | AndroidX 버전 표 (2단계에서 사용) |
| Coil | 3.6.3 | github.com/coil-kt/coil 최신 릴리스 (3단계) |
| Palette | 1.1.0 | AndroidX 버전 표 (3단계) |
| Room | 2.8.5 | AndroidX 버전 표 (6단계) |
| backdrop | 2.0.0 | github.com/Kyant0/AndroidLiquidGlass 릴리스 (5단계) |

## 빌드

```
./gradlew assembleDebug
```

GitHub Actions(`.github/workflows/build.yml`)가 push/PR마다 디버그 APK를 빌드하고 아티팩트로 올린다.

## 구현 시 내린 가정

1. **내비게이션 라이브러리**: 명세대로 Navigation Compose(2.10.2)를 쓴다. Navigation 3도 안정 버전이 있으나 명세에 따라 채택하지 않았다.
2. **NP UI**: 내비게이션 목적지가 아니라 앱 루트의 오버레이로 둔다. 3단계에서 드래그로 열고 닫는 동작을 붙이기 쉽다.
3. **Room**: 안정 버전 2.8.5를 쓴다. 새 `room3`(3.0.3)도 있으나 6단계에서 필요할 때 다시 판단한다.
4. **포인트 컬러**: `#FA2D48`(빨강 계열)이며 `ui/theme/Color.kt` 한 곳에서 바꾼다.
5. **빌드 도구 조합**: AGP 9의 내장 Kotlin + KSP + Hilt 조합이다.

## 알려진 한계

- 이 코드는 작성 환경에서 컴파일하지 못했다(Maven 저장소 접근 불가). 정적 점검(XML 유효성, 괄호 균형, 문자열 리소스 참조)만 했고, **첫 Actions 빌드 결과가 실제 검증**이다. 실패하면 로그를 알려주면 바로 수정한다.
- backdrop 2.0.0은 JetBrains Compose 1.12 기반이다. androidx Compose 1.13과 함께 쓸 때의 호환성은 5단계에서 확인한다.
