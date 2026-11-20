# library-checkout-system

- 자바 기반 텍스트 도서 대출 관리 프로그램
- 도서﹒회원 등록, 대여﹒반납 처리

## 기능
- 도서 등록(같은 제목 중복 등록 방지)
- 회원 등록(같은 ID 중복 등록 방지)
- 도서 대여/반납
- 회원 당 대여 한도 3권
- 전체 도서 목록, 대여 상태 조회

## 실행 방법
- JDK 설치 필요(개발환경: JDK 21.0.12)
```
javac -d out src/*.java
java -cp out Main
```
- IntelliJ: `Main.java` 열고 실행 버튼 누르기

## 클래스 구조
- Rentable: 대여 가능한 항목이 구현할 인터페이스
- Book: Rentable을 구현한 도서 
- Member: 회원 정보와 현재 대여 중인 목록 관리
- Library: 도서와 회원 목록을 관리하고 대여·반납 처리
- Main: 메뉴 입력 받아 Library 호출 

## to-do
- 회원별 대여 목록 조회 [ ]
- 도서 검색 메뉴 [ ] 
- 파일 저장/불러오기 [ ]# library-checkout-system
