# library-checkout-system

![실행화면](images/gui.png)

- 도서 대출 관리 프로그램
- 도서·회원 등록, 대여·반납 처리

## 기능
- 도서 등록(같은 제목 중복 등록 방지)
- 회원 등록·로그인·로그아웃
- 회원 로그인 5회 실패 시 잠김(잠김 해제 현재 미구현)
- 도서 대여·반납
- 회원당 대여 한도 3권
- 전체 도서 목록, 대여 상태 조회

## 실행 방법
- JDK 설치 필요(개발환경: JDK 21.0.12)

```
javac -d out src/*.java
java -cp out LibraryGUI
```

- IDE: `LibraryGUI.java` 열고 실행 버튼 누르기

## to-do
- [ ] 회원별 대여 목록 조회
- [ ] 도서 검색 메뉴