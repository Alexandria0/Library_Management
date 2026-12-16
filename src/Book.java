
public class Book {
    private int id;
    private String title;
    private String author;
    private int year_publication;
    private boolean borrowed;

    public Book(int id, String title, String author, int year_publication, boolean borrowed){
        this.id = id;
        this.title = title;
        this.author = author;
        this.year_publication = year_publication;
        this.borrowed = borrowed;
    }
    public Book(int id, String title, String author, int year_publication){
        this.id = id;
        this.title = title;
        this.author = author;
        this.year_publication = year_publication;
        this.borrowed = false;
    }
    public int getId(){
        return this.id;
    }
    public String getTitle(){
        return this.title;
    }
    public String getAuthor(){
        return this.author;
    }
    public int getYear_publication(){
        return this.year_publication;
    }
    public boolean isBorrowed(){
        return this.borrowed;
    }
    public void setId(int id){
        this.id = id;
    }
    public void setTitle(String title){
        this.title = title;
    }
    public void setAuthor(String author){
        this.author = author;
    }
    public void setYear_publication(int year_publication){
        this.year_publication = year_publication;
    }
    public void borrowBook(){
        if(this.borrowed){
            System.out.println("Cartea este deja imprumutata!");
        } else {
            this.borrowed = true;
            System.out.println("Cartea a fost imprumutata");
        }
    }
    public void returnBook(){
        if(!this.borrowed){
            System.out.println("Cartea nu este imprumutata");
        } else {
            this.borrowed = false;
            System.out.println("Cartea a fost returnata!");
        }
    }
    @Override
    public String toString(){
        return this.title + " " + this.author + " " + this.year_publication + " " + this.borrowed;
    }
}
