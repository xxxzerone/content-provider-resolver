# 📋 레시피 Reader 앱 구현 로드맵 (Clean Architecture)
## 1. Data Layer (데이터 계층)

외부 시스템(Content Provider)에서 데이터를 가져오고 도메인 모델로 변환하는 역할을 합니다.

- External Data Source 구현:
    - ContentResolver를 사용하여 레시피 앱이 제공하는 특정 URI에 쿼리를 날리는 로직 작성.
- Data Mapper 작성:
  - ContentResolver로부터 반환된 Cursor 객체를 도메인 계층에서 사용할 수 있는 순수한 Data Class(Recipe)로 변환하는 유틸리티 작성.
- Repository Implementation:
  - Domain 계층의 인터페이스를 구현하며, Data Source를 통해 데이터를 가져와 전달하는 로직 구현.

## 2. Domain Layer (도메인 계층)

앱의 비즈니스 로직을 포함하며, 안드로이드 프레임워크나 데이터 소스로부터 완전히 독립적입니다.

- Entity/Model 정의:
  - 리더 앱 내부에서 사용할 Recipe 데이터 모델 정의.
- Repository Interface:
  - 데이터를 가져오기 위한 추상화된 메서드(getRecipes()) 정의.
- Use Case 구현:
  - GetExternalRecipesUseCase: Repository를 호출하여 외부 레시피 데이터를 읽어오는 단일 비즈니스 로직 작성.

## 3. Presentation Layer (표현 계층)

사용자에게 데이터를 보여주고 UI 상태를 관리합니다.
- ViewModel 구현:
  - UseCase를 실행하여 데이터를 요청하고, UI에 보여줄 상태(Loading, Success, Error)를 관리.
- UI (Activity/Fragment/Compose) 구현:
  - ViewModel을 관찰하여 전달받은 레시피 목록을 화면(RecyclerView 등)에 출력.

## 4. Framework & Config (프레임워크 및 설정)

안드로이드 시스템에 접근 권한을 알리고 통신을 준비하는 필수 설정입니다.

- AndroidManifest.xml 설정 (<queries>):
  - 안드로이드 11(API 30) 이상에서는 타겟 앱의 패키지명이나 Provider의 authority를 <queries> 태그에 명시해야 접근 가능.
- Contract 클래스 작성:
  - 레시피 앱의 Authority, Path, URI, Column Name 등을 상수로 정의하여 ContentResolver 사용 시 오타 방지 및 유지보수성 확보.

## 💡 구조 요약 (Data Flow)

1. UI가 ViewModel에 데이터 요청.
2. ViewModel이 UseCase 실행.
3. UseCase가 Repository 인터페이스 호출.
4. Repository Impl이 ContentResolver를 통해 외부 앱 데이터 획득.
5. Mapper가 데이터를 변환하여 거꾸로 UI까지 전달.