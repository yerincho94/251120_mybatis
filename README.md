# 251120_mybatis 학습 내용 요약

## 1. 프로젝트 구조

- `src/main/java`: Java 소스 코드가 위치합니다.
    - `kr.java.mybatis.config`: MyBatis 설정과 관련된 클래스가 위치합니다.
    - `kr.java.mybatis.controller`: Spring MVC 컨트롤러가 위치합니다.
        - `MainController`: 메인 페이지, 회원가입, 로그인, 로그아웃을 처리합니다.
        - `PostController`: 게시글의 CRUD(생성, 조회, 수정, 삭제)를 처리합니다.
    - `kr.java.mybatis.model`: 데이터 모델과 관련된 클래스가 위치합니다.
        - `domain`: 데이터베이스 테이블과 매핑되는 도메인 객체가 위치합니다. (예: `Post.java`)
        - `dto`: 데이터 전송 객체(DTO)가 위치합니다. (예: `PostDTO.java`, `LoginDTO.java`)
        - `mapper`: MyBatis 매퍼 인터페이스가 위치합니다. (예: `PostMapper.java`)
    - `kr.java.mybatis.service`: 비즈니스 로직을 처리하는 서비스 클래스가 위치합니다.
        - `PostService`: 게시글 관련 비즈니스 로직을 처리하는 인터페이스입니다.
        - `PostServiceImpl`: `PostService`의 구현체입니다.
- `src/main/resources`: 설정 파일 및 리소스 파일이 위치합니다.
    - `mapper`: MyBatis 매퍼 XML 파일이 위치합니다. (예: `PostMapper.xml`)
- `src/main/webapp`: 웹 애플리케이션 관련 파일이 위치합니다.
    - `WEB-INF/views`: JSP 뷰 파일이 위치합니다.

## 2. 주요 기능

### 2.1. 회원 관리

- **회원가입**: 사용자는 아이디와 비밀번호를 입력하여 회원가입을 할 수 있습니다.
- **로그인**: 가입된 아이디와 비밀번호로 로그인을 할 수 있습니다. 로그인 성공 시 세션에 사용자 정보가 저장됩니다.
- **로그아웃**: 세션을 무효화하여 로그아웃을 처리합니다.

### 2.2. 게시글 관리

- **게시글 작성**: 로그인한 사용자는 게시글을 작성할 수 있습니다.
- **게시글 목록 조회**: 메인 페이지에서 전체 게시글 목록을 조회할 수 있습니다.
- **게시글 상세 조회**: 특정 게시글을 선택하여 상세 내용을 조회할 수 있습니다.
- **게시글 수정**: 자신이 작성한 게시글을 수정할 수 있습니다.
- **게시글 삭제**: 자신이 작성한 게시글을 삭제할 수 있습니다.

## 3. 사용된 기술

- **Spring Framework**: 웹 애플리케이션의 전체적인 구조를 담당합니다.
- **MyBatis**: 데이터베이스와의 연동을 위해 사용되었습니다. `PostMapper.java` 인터페이스와 `PostMapper.xml` 파일을 통해 SQL 쿼리를 관리합니다.
- **JSP (JavaServer Pages)**: 뷰를 렌더링하기 위해 사용되었습니다.
- **H2 Database (추정)**: 인메모리 데이터베이스로 추정됩니다. (설정 파일 확인 필요)

## 4. 학습 포인트

- Spring MVC를 이용한 웹 애플리케이션 개발 방법을 학습했습니다.
- MyBatis를 사용하여 데이터베이스와 연동하는 방법을 학습했습니다.
- DTO(Data Transfer Object)를 사용하여 계층 간 데이터 전송을 효율적으로 관리하는 방법을 학습했습니다.
- 세션을 이용한 사용자 인증 및 권한 관리 방법을 학습했습니다.
- RESTful API 스타일의 URL 매핑을 통해 게시글의 CRUD 기능을 구현하는 방법을 학습했습니다.
- `RedirectAttributes`를 사용하여 리다이렉트 시점에 메시지를 전달하는 방법을 학습했습니다.
