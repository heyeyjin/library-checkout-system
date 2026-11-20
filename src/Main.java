import java.util.Scanner;

public class Main {
    private static final int MAX_CHECKOUT_LIMIT = 3;
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        while(true){
            System.out.println("""
                    ---------------------------------------
                    1.도서 등록
                    2.회원 등록
                    3.대여
                    4.반납
                    5.목록 보기
                    0.종료
                    ---------------------------------------
                    """);

            String input = scanner.nextLine();
            int choice;
            try{
                choice = Integer.parseInt(input);
            } catch(NumberFormatException e){
                System.out.println("숫자를 입력해주세요.");
                continue;
            }

            if(choice == 1){
                System.out.print("제목: ");
                String title = scanner.nextLine().trim();
                System.out.print("저자: ");
                String author = scanner.nextLine().trim();

                if(title.isEmpty() || author.isEmpty()){
                    System.out.println("제목과 저자를 모두 입력해주세요.");
                    continue;
                }

                library.addBook(new Book(title, author));
            }else if(choice == 2){
                System.out.print("이름: ");
                String name = scanner.nextLine().trim();
                System.out.print("ID: ");
                String id = scanner.nextLine().trim();

                if(name.isEmpty() || id.isEmpty()){
                    System.out.println("이름과 ID를 모두 입력해주세요.");
                    continue;
                }

                library.addMember(new Member(name, id, MAX_CHECKOUT_LIMIT));
            }else if(choice == 3){
                System.out.print("ID: ");
                String memberId = scanner.nextLine().trim();
                System.out.print("제목: ");
                String title = scanner.nextLine().trim();

                library.rentBook(memberId, title);
            }else if(choice == 4){
                System.out.print("ID: ");
                String memberId = scanner.nextLine().trim();
                System.out.print("제목: ");
                String title = scanner.nextLine().trim();

                library.returnBook(memberId, title);
            }else if(choice == 5){
                library.printAllBooks();
            }else if(choice == 0){
                System.out.println("프로그램을 종료합니다. 안녕히 가세요.");
                break;
            }else{
                System.out.println("잘못된 입력입니다.");
            }
        }
        scanner.close();
    }
}