import java.util.ArrayList;

public class Library {
    private final ArrayList<Book> books = new ArrayList<>();
    private final ArrayList<Member> members = new ArrayList<>();

    public void addBook(Book book){
        if(findBookByTitle(book.getTitle())!=null){
            System.out.println("이미 등록된 도서입니다.");
            return;
        }
        books.add(book);
    }
    public void addMember(Member member){
        if(findMemberById(member.getMemberId())!=null){
            System.out.println("이미 존재하는 회원 ID입니다.");
            return;
        }
        members.add(member);
    }
    public void rentBook(String memberId, String title){
        Member member = findMemberById(memberId);
        Book book = findBookByTitle(title);

        if(member==null){
            System.out.println("존재하지 않는 회원입니다.");
        } else if(book==null){
            System.out.println("등록된 도서가 없습니다.");
        } else if (book.isRented()) {
            System.out.println("이미 대여 중인 도서입니다.");
        } else if (!member.canRent()) {
            System.out.println("대여 한도를 초과했습니다.");
        }else {
            book.rent();
            member.addRentedBook(book);
        }
    }
    public void returnBook(String memberId, String title){
        Member member = findMemberById(memberId);
        Book book = findBookByTitle(title);

        if(member==null){
            System.out.println("존재하지 않는 회원입니다.");
        } else if(book==null){
            System.out.println("존재하지 않는 도서입니다.");
        }else if(member.removeRentedBook(book)){
            book.returnItem();
        }
    }
    public Book findBookByTitle(String title){
        for(Book book : books){
            if(book.getTitle().equalsIgnoreCase(title)){
                return book;
            }
        }
        return null;
    }
    public Member findMemberById(String memberId){
        for(Member member: members){
            if(member.getMemberId().equals(memberId)){
                return member;
            }
        }
        return null;
    }
    public void printAllBooks(){
        if(books.isEmpty()){
            System.out.println("등록된 도서가 없습니다.");
        }else{
            for(Book book:books){
                book.displayInfo();
            }
        }
    }
}