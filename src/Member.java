public class Member {
    private static final int MAX_FAILED_ATTEMPTS = 5;
    private static final int MAX_RENT_LIMIT = 3;

    private int failedCount = 0;
    private final String memberID;
    private final String memberPW;
    private final Rentable[] rentedBooks;
    private int rentedCount;

    public Member(String memberID, String memberPW){
        this.memberID = memberID;
        this.memberPW = memberPW;
        this.rentedBooks = new Rentable[MAX_RENT_LIMIT];
        this.rentedCount = 0;
    }
    public String getMemberID(){return memberID;}
    //대여 가능 여부 확인
    public boolean canRent(){
        return this.rentedCount < rentedBooks.length;
    }
    //대여 처리
    public void addRentedBook(Rentable book){
        if(!canRent()){
            return;
        }
        rentedBooks[rentedCount] = book;
        rentedCount++;
    }
    //반납 처리
    public boolean removeRentedBook(Rentable book){
        for(int i = 0; i < rentedCount; i++){
            if(rentedBooks[i] == book){
                rentedBooks[i] = rentedBooks[rentedCount -1];
                rentedBooks[rentedCount - 1] = null;
                rentedCount--;
                return true;
            }
        }
        return false;
    }
    //잠금 처리
    public boolean isLocked(){
        return failedCount>=MAX_FAILED_ATTEMPTS;
    }
    //비밀번호 확인
    public boolean checkPW(String input){
        if (memberPW.equals(input)) {
            failedCount = 0; //성공 시 횟수 초기화
            return true;
        }
        failedCount++;
        return false;
    }
}