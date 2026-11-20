public class Member {
    private final String name;
    private final String memberId;
    private final Rentable[] rentedBooks;
    private int rentedCount;

    public Member(String name, String memberId, int maxRentLimit){
        this.name = name;
        this.memberId = memberId;
        this.rentedBooks = new Rentable[maxRentLimit];
        this.rentedCount = 0;
    }
    public String getMemberId(){
        return memberId;
    }
    //1. 대여 가능 여부 확인
    public boolean canRent(){
        return this.rentedCount < rentedBooks.length;
    }
    //2. 대여 처리
    public void addRentedBook(Rentable book){
        if(!canRent()){
            System.out.println(name + " 회원은 더이상 대여하실 수 없습니다. (최대: " + rentedBooks.length + "권)");
            return;
        }
        rentedBooks[rentedCount] = book;
        rentedCount++;
    }
    //3. 반납 처리
    public boolean removeRentedBook(Rentable book){
        for(int i = 0; i < rentedCount; i++){
            if(rentedBooks[i] == book){
                rentedBooks[i] = rentedBooks[rentedCount -1];
                rentedBooks[rentedCount - 1] = null;

                rentedCount--;

                return true;
            }
        }
        System.out.println(name + " 회원의 대여 목록에서 해당 책을 찾을 수 없습니다.");
        return false;
    }
}