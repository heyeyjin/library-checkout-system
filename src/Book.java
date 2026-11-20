public class Book implements Rentable{
    private final String title;
    private final String author;
    private boolean isRented;

    public Book(String title, String author){
        this.title = title;
        this.author = author;
        this.isRented = false;
    }

    public String getTitle(){
        return title;
    }

    @Override
    public void rent(){
        if(isRented){
            System.out.println(title + "은(는) 이미 대여 중인 도서입니다.");
        }else{
            isRented = true;
            System.out.println(title + "이(가) 대여되었습니다.");
        }
    }
    @Override
    public  void returnItem(){
        if (!isRented) {
            System.out.println(title + "은(는) 대여 중인 도서가 아닙니다.");
        }else{
            isRented = false;
            System.out.println(title + "이(가) 반납되었습니다.");
        }
    }

    @Override
    public boolean isRented(){
        return isRented;
    }
    public void displayInfo(){
        String status = isRented ? "대여 중" : "대여 가능";
        System.out.println("제목: " + title + " | 저자: " + author + " | 상태: " + status);
    }
}