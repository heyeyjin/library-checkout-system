public class Book implements Rentable{
    private final String title;
    private final String author;
    private boolean isRented;

    public Book(String title, String author){
        this.title = title;
        this.author = author;
        this.isRented = false;
    }
    public String getTitle() {return title;}
    public String getAuthor() {return author;}

    @Override
    public void rent(){
        isRented = true;
    }
    @Override
    public  void returnItem(){
        isRented = false;
    }
    @Override
    public boolean isRented(){
        return isRented;
    }
}