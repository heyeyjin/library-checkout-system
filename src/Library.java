import java.util.ArrayList;

public class Library {
    private final ArrayList<Book> books = new ArrayList<>();
    private final ArrayList<Member> members = new ArrayList<>();
    private void verifyPW(Member member, String memberPW) throws LibraryException{
        if(member.isLocked()){
            throw new LibraryException("비밀번호 5회 오류로 로그인이 제한되었습니다. 안내데스크에 문의해주세요.");
        }
        if(!member.checkPW(memberPW)){
            if (member.isLocked()){ //5번째 실패로 잠김
                throw new LibraryException("비밀번호 5회 오류로 로그인이 제한되었습니다. 안내데스크에 문의해주세요.");
            }
            throw new LibraryException("비밀번호가 일치하지 않습니다.");
        }
    }

    public void addBook(Book book) throws LibraryException{
        if(findBookByTitle(book.getTitle())!=null) {
            throw new LibraryException("이미 등록된 도서입니다.");
        }
        books.add(book);
    }
    public void addMember(Member member) throws LibraryException{
        if(findMemberByID(member.getMemberID())!=null){
            throw new LibraryException("이미 존재하는 회원 ID입니다.");
        }
        members.add(member);
    }
    public Member login(String memberID, String memberPW) throws LibraryException{
        Member member = findMemberByID(memberID);
        if(member==null){
            throw new LibraryException("존재하지 않는 회원입니다.");
        }
        verifyPW(member, memberPW);
        return member;
    }
    public void rentBook(String memberID, String title) throws LibraryException {
        Member member = findMemberByID(memberID);
        Book book = findBookByTitle(title);

        if (member == null) {
            throw new LibraryException("존재하지 않는 회원입니다.");
        }
        if (book == null) {
            throw new LibraryException("존재하지 않는 도서입니다.");
        }
        if (book.isRented()) {
            throw new LibraryException("이미 대여 중인 도서입니다.");
        }
        if (!member.canRent()) {
            throw new LibraryException("대여 한도를 초과했습니다.");
        }
        book.rent();
        member.addRentedBook(book);
    }
    public void returnBook(String memberID, String title) throws LibraryException{
        Member member = findMemberByID(memberID);
        Book book = findBookByTitle(title);

        if(member==null){
            throw new LibraryException("존재하지 않는 회원입니다.");
        }if(book==null){
            throw new LibraryException("존재하지 않는 도서입니다.");
        }if(!member.removeRentedBook(book)){
            throw new LibraryException("해당 회원이 대여한 도서가 아닙니다.");
        }
        book.returnItem();
    }

    public Book findBookByTitle(String title){
        for(Book book : books){
            if(book.getTitle().equalsIgnoreCase(title)){
                return book;
            }
        }
        return null;
    }
    public Member findMemberByID(String memberID){
        for(Member member: members){
            if(member.getMemberID().equals(memberID)){
                return member;
            }
        }
        return null;
    }
    public ArrayList<Book> getBooks(){
        return new ArrayList<>(books);
    }
}